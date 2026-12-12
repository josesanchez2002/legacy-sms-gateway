# 05. Tests for error paths

Type: missing tests. Difficulty: medium.

## Context
The fake carrier can fail on purpose: numbers ending in `0000` get an HTTP 500, numbers ending in `9999` answer after 8 seconds. Nothing tests what the gateway does in those cases, or with bad input.

## Scope
In:
- Invalid numbers: empty, letters, too short, too long.
- Malformed request bodies: missing field, not JSON.
- Carrier failure (`...0000`) and carrier timeout (`...9999`).
- Message text containing an apostrophe.

Out:
- Fixing the behaviour (tasks 13, 14, 17).

## Acceptance criteria
- [ ] One test per case above, green on the untouched code.
- [ ] The timeout test is tagged or otherwise kept out of the fast unit-test run, and you note how long it takes.
- [ ] Every surprising result is listed in the task file for the task that will fix it.
