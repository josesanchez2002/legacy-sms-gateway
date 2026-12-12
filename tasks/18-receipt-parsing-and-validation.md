# 18. Receipt parsing crashes and phone validation disagrees with itself

Type: bug and duplication. Difficulty: medium.

## Context
- A receipt without a `status` field returns a 500 instead of a 400.
- Phone numbers are validated in two places with two different rules. A number the send endpoint accepts can be rejected when its receipt comes back.
- Unknown carrier statuses are ignored without a trace.

## Scope
In:
- One place that validates and normalises phone numbers, used by both flows.
- Clear handling of malformed receipts and unknown statuses.

Out:
- Full E.164 parsing with a library (you may propose it; ask before adding the dependency).

## Acceptance criteria
- [ ] A table-driven test of phone numbers (valid, invalid, local, international) against the single validator.
- [ ] Every number accepted on send is accepted in a receipt.
- [ ] Malformed receipts return 400 and are logged; unknown statuses are logged.
- [ ] Only one phone validation rule exists in the code.
