# 17. Hand-rolled JSON in and out of the API

Type: refactor and bug. Difficulty: medium.

## Context
`SmsController` reads JSON with `indexOf` and builds JSON by adding strings together. It breaks on valid input (escaped quotes, fields in a different order, a missing field) and can produce invalid JSON output (a message with `"` in the error text).

## Scope
In:
- Request and response types for the three endpoints.
- Let Spring do the JSON parsing and writing.
- Validation of required fields with clear 400 responses.

Out:
- Changing endpoint paths or field names. The public API stays the same.

## Acceptance criteria
- [ ] Tests (written before the change) for: escaped quote in `text`, fields in reverse order, missing `to`, body that is not JSON.
- [ ] All responses are valid JSON with `Content-Type: application/json`.
- [ ] No `indexOf`-based parsing and no JSON built by string concatenation remain.
- [ ] Existing characterisation tests pass, except changes you listed as intended.
