# Legacy SMS Gateway: refactoring kata

You've just inherited `sms-gateway` v0.9.3. It was written around 2014, the author left long ago, and it bills real customers. Finance and Support have raised the tickets below. Your job is to fix the bugs **without breaking anything that currently works**, then pay down the debt.

Don't open `SPOILERS.md` until you've had a real go. It lists every planted problem.

## Run it

```bash
mvn test                                   # the existing "tests" (they pass, which tells you very little)
mvn -q compile && java -cp target/classes com.legacy.smsgw.Main
```

Run `Main` several times. Not every bug shows up on every run.

## Ticket queue

| Ticket | Raised by | Report |
|---|---|---|
| SMSGW-101 | Support | "Only some of our customers show up after a restart. Smith, Jones & Partners say they can't send at all." |
| SMSGW-102 | Finance | "Brightside Dental (AU) is being charged 15c per SMS. AU customers are meant to pay 5c." |
| SMSGW-103 | Customer | "My patient got the same appointment reminder twice." |
| SMSGW-104 | Finance | "The supplier billing report has a row with no supplier name, and the revenue numbers look like `0.44999999999999996`." |
| SMSGW-105 | Finance | "The segments column in the supplier report doesn't match what the suppliers invoice us for long messages." |
| SMSGW-106 | Customer | "We were charged for messages that were never sent." |
| SMSGW-107 | Support | "Kiwi Plumbing and Harbour Physio are over their monthly quota but can still send." |
| SMSGW-108 | Ops | "The nightly job sometimes crashes with `ConcurrentModificationException`." |
| SMSGW-109 | Ops | "Under load, the `sent` stat and customer balances drift. Can't reproduce on my laptop." |
| SMSGW-110 | Support | "NZ numbers like `021 555 1234` get rejected, and a customer typed `+61 412-345-678` which also failed." |
| SMSGW-111 | Finance | "Messages with emoji cost us more from the supplier than we charge the customer." |
| SMSGW-112 | Security | "Pen test found credentials in the repo." |

## Suggested missions (in order)

1. **Characterisation tests first.** Before changing anything, pin current behaviour with tests (including the wrong behaviour). You'll need to break some dependencies to make this testable: the `Random` in `SupplierGateway`, the singleton, `new Date()`.
2. **Fix the tickets**, one commit per ticket, each with a failing test first.
3. **Refactor the design.** Split `MessageManager`. Encapsulate `Message`. Replace `double` money. Kill the singleton with constructor injection. Replace `Vector`/`Hashtable`/raw types. Introduce enums for status and country. Make the date handling `java.time`.
4. **Modernise.** Records, sealed types or switch expressions where they genuinely help. Proper retry with backoff. Real resource handling.
5. **Stretch:**
   - Wrap it in Spring Boot with a REST API (`POST /messages`, `GET /reports/suppliers`) and a Postgres schema via Flyway, tested with Testcontainers.
   - Ingest DLRs from a Kafka topic instead of a file, with idempotent processing and a dead-letter topic for unparseable receipts.
   - Containerise it and deploy to a local Kubernetes cluster (kind or minikube).

## Rules of the game

- Keep `Main` producing the same *correct* output as you go. Small, safe steps.
- Every bug fix gets a regression test.
- Keep a short `DECISIONS.md` noting why you made each design call. It makes good material to talk through in an interview.
