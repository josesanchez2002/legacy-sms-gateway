# 09. Receipt handling gets slower every hour

Type: memory leak. Difficulty: medium to hard.

## Context
Receipts are fast after a restart and get slower all day. CPU on the receipt endpoint rises with the total number of messages ever sent, not with traffic. Heap dumps show thousands of small anonymous objects that each keep a whole `SmsRecord` alive.

## Scope
In:
- Find what is registered on each send and never removed.
- Fix it so work done per receipt does not depend on how many messages were sent before.
- The shared collection involved is read and written from different threads. Look at what happens if a receipt arrives while a message is being sent.

Out:
- Introducing Spring application events or a message broker. A simple fix is fine.

## Acceptance criteria
- [ ] A test that sends N messages and delivers receipts for all of them leaves zero leftover registrations.
- [ ] Time to process one receipt does not grow with N (a rough timing check in a test is enough).
- [ ] The log line for each delivered message still appears exactly once.
- [ ] No `ConcurrentModificationException` under concurrent send and receipt (write a test that runs both in parallel).
