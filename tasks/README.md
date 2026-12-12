# Legacy SMS gateway: tasks to fix

The `legacy` package is deliberately bad: Java 6/7 style, no real tests, memory and resource leaks, swallowed errors and a few plain bugs. Each file here is one thing to fix, with Context, Scope and Acceptance criteria. None of them give the answer.

Suggested order: write tests first (01 to 05), then fix leaks (06 to 11), then bugs (12 to 19), then refactor (20 to 25). Every fix starts with a test that fails.

| # | Task | Type |
|---|---|---|
| 01 | Replace the meaningless SmsManagerTest | Missing tests |
| 02 | Characterisation tests for sending | Missing tests |
| 03 | Characterisation tests for receipts | Missing tests |
| 04 | Characterisation tests for status lookup | Missing tests |
| 05 | Tests for error paths | Missing tests |
| 06 | App hangs after lookups for unknown messages | Resource leak |
| 07 | Thread count grows with every SMS | Thread leak |
| 08 | Status cache grows forever | Memory leak |
| 09 | Receipt handling gets slower every hour | Memory leak |
| 10 | Per-thread audit trail grows forever | Memory leak |
| 11 | Carrier client leaks connections on errors | Resource leak |
| 12 | Status still SENT after delivery | Bug |
| 13 | Apostrophes fail, SQL injection | Bug, security |
| 14 | Carrier failures stay QUEUED | Swallowed errors |
| 15 | Long messages silently truncated | Bug |
| 16 | Special characters corrupted | Bug |
| 17 | Hand-rolled JSON | Refactor, bug |
| 18 | Receipt parsing and duplicate validation | Bug, duplication |
| 19 | Shared state not thread-safe | Concurrency |
| 20 | Static singletons and field injection | Refactor |
| 21 | Hard-coded config and a secret | Refactor, security |
| 22 | System.out logging and personal data in logs | Refactor, privacy |
| 23 | Dead code and a broken data class | Clean-up, bug |
| 24 | Split the send method | Refactor |
| 25 | Modernise the Java style | Refactor |

## Handy commands
```bash
./mvnw verify                                  # build and test (no Docker needed)
./mvnw spring-boot:run                         # start on :8080, in-memory H2
curl -H 'Content-Type: application/json' -XPOST localhost:8080/api/sms -d '{"to":"+61400111222","text":"hello"}'
curl localhost:8080/api/sms/<id>
curl -XPOST localhost:8080/api/receipts -d 'ref=<carrierRef>&status=DELIVRD'
jcmd <pid> Thread.print | grep -c '"pool-'     # count leaked threads
jcmd <pid> GC.class_histogram | head -20       # what is filling the heap
```
The H2 console is at http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:smsgateway`, user `sa`, no password).
