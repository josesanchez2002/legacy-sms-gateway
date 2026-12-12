# 24. Split the send method into single-purpose pieces

Type: refactor. Difficulty: medium to hard.

## Context
`SmsManager.sendSms` validates, normalises, saves, calls the carrier, updates status, logs, audits and registers listeners, in one long method. It is the hardest code in the repo to test or change.

## Scope
In:
- Break it into small methods or classes, each with one job (for example validation, persistence, carrier call).
- Methods under 20 lines, as CLAUDE.md asks.

Out:
- Changing behaviour. Do this only after tasks 02 to 05 are green; they are your safety net.

## Acceptance criteria
- [ ] All characterisation tests pass unchanged.
- [ ] No method in the send path is longer than 20 lines.
- [ ] Each new class has its own unit tests.
- [ ] Done as a series of small commits, each green, each reviewed with Claude Code.
