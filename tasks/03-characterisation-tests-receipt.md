# 03. Characterisation tests for delivery receipts

Type: missing tests. Difficulty: medium.

## Context
`POST /api/receipts` is how the carrier reports delivery. It has no tests, and several later tasks (04, 09, 12, 18) change code it runs through.

## Scope
In:
- Tests for each carrier status code the processor knows about, plus one it does not know.
- A receipt for a carrier reference that does not exist.
- Assert the response and the stored status and failure reason.

Out:
- Fixing anything. Record surprises as `// CHARACTERISATION:` comments.

## Acceptance criteria
- [ ] One test per known carrier status, one for an unknown status, one for an unknown reference.
- [ ] Each test sets up its own message first (send it, or insert a row).
- [ ] All green on the untouched code; no production code changed.
