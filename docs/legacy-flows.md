# Legacy request flows

The three request flows through `dev.josesanchez.smsgateway.legacy`: send, receipt and status.
This file describes what the code does, not whether it is correct.

Note: `FakeCarrierController` only implements `/fake-carrier/send`. It never posts receipts back,
so to try the receipt flow locally you post to `/api/receipts` yourself (for example with `curl`).

```mermaid
sequenceDiagram
    participant Client
    participant Ctl as SmsController
    participant Mgr as SmsManager
    participant Cache as MessageCache
    participant DB as sms_message
    participant Car as CarrierConnection → FakeCarrier
    participant Rcpt as Receipt sender (carrier / curl)
    participant RP as ReceiptProcessor
    participant L as ReceiptListeners

    Note over Client,L: Send
    Client->>Ctl: POST /api/sms {"to","text"}
    Ctl->>Mgr: sendSms(to, text)
    Note right of Mgr: validate + normalise number,<br/>truncate text to 160
    alt invalid number
        Mgr-->>Ctl: null
        Ctl-->>Client: 400 invalid request
    end
    Mgr->>DB: INSERT status=QUEUED
    Mgr->>Cache: put(id, rec)
    Mgr->>Car: send(to, text)
    Car-->>Mgr: carrier ref or null
    alt ref returned
        Mgr->>DB: UPDATE status=SENT, carrier_ref
    end
    Mgr->>L: register(listener for this ref)
    Ctl-->>Client: 202 {"id","status"}

    Note over Client,L: Receipt
    Rcpt->>Ctl: POST /api/receipts ref=..&status=..&to=..
    Ctl->>RP: process(body)
    alt bad "to" number
        Ctl-->>Rcpt: 400 bad receipt
    end
    Note right of RP: DELIVRD → DELIVERED<br/>UNDELIV/REJECTD/EXPIRED → FAILED<br/>other → no change
    RP->>DB: UPDATE status, failure_reason WHERE carrier_ref
    RP->>L: fire(ref, newStatus)
    Ctl-->>Rcpt: 200 OK

    Note over Client,L: Status
    Client->>Ctl: GET /api/sms/{id}
    Ctl->>Mgr: getStatus(id)
    Mgr->>Cache: get(id)
    alt cache miss
        Mgr->>DB: SELECT * WHERE id
        Mgr->>Cache: put(id, rec)
    end
    Ctl-->>Client: 200 JSON, or 404 not found
```

## Where to check each step

| Step | File:line (under `src/main/java/dev/josesanchez/smsgateway/legacy/`) |
|---|---|
| Send endpoint | `SmsController.java:21` |
| Validation and normalisation | `SmsManager.java:24-45` |
| INSERT QUEUED, cache put | `SmsManager.java:52`, `:56` |
| Carrier call | `SmsManager.java:59`, `CarrierConnection.java` |
| UPDATE SENT | `SmsManager.java:65` |
| Listener registration | `SmsManager.java:74-92` |
| Receipt endpoint | `SmsController.java:38` |
| Receipt parsing and status mapping | `ReceiptProcessor.java:12-35` |
| Receipt UPDATE and fire | `ReceiptProcessor.java:39`, `:47` |
| Status endpoint | `SmsController.java:47` |
| Cache lookup, DB fallback | `SmsManager.java:97-122` |
