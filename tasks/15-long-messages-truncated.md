# 15. Long messages are silently cut to 160 characters

Type: bug. Difficulty: easy.

## Context
The database accepts bodies up to 1,600 characters, but anything over 160 is quietly cut before it is saved or sent. The client gets a 202 and no warning. Real SMS supports longer messages as several segments.

## Scope
In:
- Decide the rule: reject over a limit with a clear 400, or accept up to the database limit. Write the decision down.
- Make the limit configuration, not a constant in code.

Out:
- Splitting into SMS segments or counting GSM-7 vs UCS-2 characters (nice extra, separate task).

## Acceptance criteria
- [ ] Test at the limit, one over the limit and well over it.
- [ ] A message is never changed without the client being told.
- [ ] The limit is set in `application.yml`.
