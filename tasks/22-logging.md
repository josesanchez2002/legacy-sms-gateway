# 22. Replace System.out logging, and stop logging personal data

Type: refactor and privacy. Difficulty: easy to medium.

## Context
The legacy code logs with `System.out` and `printStackTrace`, builds log messages by joining strings, and writes full phone numbers and message text to the log. Logs are usually kept longer and seen by more people than the database.

## Scope
In:
- SLF4J loggers with parameterised messages and correct levels.
- Phone numbers masked, message text never logged.
- Message id in every log line for a request (MDC).

Out:
- JSON log format and log shipping (later observability day).

## Acceptance criteria
- [ ] No `System.out`, `System.err` or `printStackTrace` in main code.
- [ ] A test that captures log output for a send shows no full phone number and no message text.
- [ ] Every log line for a send includes the message id.
