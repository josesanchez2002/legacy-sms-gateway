# 04. Characterisation tests for status lookup

Type: missing tests. Difficulty: easy to medium.

## Context
`GET /api/sms/{id}` has no tests. It is the endpoint most clients would poll, and it hides a couple of the seeded bugs.

## Scope
In:
- Lookup of a message that was just sent.
- Lookup after a delivery receipt for that message.
- Lookup of an id that does not exist, and of a string that is not a UUID.
- Assert response code and exact JSON fields.

Out:
- Fixing anything you discover (see tasks 06 and 12).

## Acceptance criteria
- [ ] At least four tests, green on the untouched code.
- [ ] If a test pins behaviour you believe is wrong, it has a `// CHARACTERISATION:` comment naming the task that will fix it.
- [ ] No production code changed.
