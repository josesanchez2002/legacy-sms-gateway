# 13. Messages with an apostrophe fail, and the database is open to injection

Type: bug and security. Difficulty: easy to fix, important to understand.

## Context
Customer report: "Any message with `it's` or `don't` in it gets a 500 error, and the error text shows your SQL." That error is the visible symptom of a much worse problem in how every query in the legacy package is built.

## How to reproduce
```bash
curl -H 'Content-Type: application/json' -XPOST localhost:8080/api/sms -d "{\"to\":\"+61400111222\",\"text\":\"it's me\"}"
```

## Scope
In:
- Every SQL statement in the legacy package (send, update, lookup, receipt).
- Error responses must not reveal SQL or internal details.

Out:
- Moving to Spring Data or an ORM.

## Acceptance criteria
- [ ] Failing test first: a message with an apostrophe is stored and returned exactly as sent.
- [ ] A test that tries to inject SQL through `text`, the `id` path variable and the receipt `ref` shows it is treated as plain data.
- [ ] No SQL in the legacy package is built by joining strings with user input.
- [ ] A 500 response body contains no SQL or exception message.
