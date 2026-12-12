# 02. Characterisation tests for sending an SMS

Type: missing tests. Difficulty: medium.

## Context
`POST /api/sms` has no tests. Before you refactor anything in the send path you need tests that pin down what it does today, right or wrong.

## Scope
In:
- Tests through HTTP (`MockMvc` or a real port) against the in-memory database and the fake carrier.
- Cases: a valid international number, a local number with spaces and dashes, an empty `text`, a `text` longer than 160 characters.
- Assert the response code and body, and what ends up in the `sms_message` table.

Out:
- Error paths (task 05).
- Fixing anything you find. Odd behaviour gets a `// CHARACTERISATION:` comment and its own task.

## Acceptance criteria
- [ ] At least four tests, all green on the untouched code.
- [ ] Each test checks both the HTTP response and the stored row.
- [ ] Tests do not depend on each other or on run order (the database is shared in memory).
- [ ] No production code changed.
