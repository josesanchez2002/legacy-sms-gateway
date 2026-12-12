# 14. Carrier failures and timeouts leave messages QUEUED forever

Type: bug (swallowed errors). Difficulty: medium.

## Context
Messages to numbers ending in `0000` (carrier 500) or `9999` (carrier timeout) come back as `QUEUED` and stay that way. Nothing retries them, `failure_reason` is empty, and the client is never told. The real cause is thrown away somewhere between the carrier client and the API.

## Scope
In:
- Find every place an exception or error is caught and dropped in the legacy package (there is more than one).
- Decide and document what the API should return and store for carrier failure and timeout.
- The receipt path has its own swallowed error; include it.

Out:
- Automatic retries (that is later Kafka work).

## Acceptance criteria
- [ ] Your chosen behaviour is written in the task notes before you code it.
- [ ] Tests for carrier 500 and timeout assert the new status, `failure_reason` and HTTP response.
- [ ] No empty catch blocks and no catch that drops the original exception remain in the legacy package.
- [ ] Each changed characterisation test is listed in the commit message as an intended behaviour change.
