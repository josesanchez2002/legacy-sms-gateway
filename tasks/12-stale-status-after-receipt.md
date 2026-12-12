# 12. Status lookup still says SENT after the message was delivered

Type: bug. Difficulty: easy to medium.

## Context
Customer report: "The carrier confirmed delivery an hour ago, but your API still says SENT." The database row says `DELIVERED`.

## How to reproduce
1. Send a message and note the `id`.
2. `GET /api/sms/{id}` and note the `carrierRef`.
3. `POST /api/receipts` with body `ref=<carrierRef>&status=DELIVRD`.
4. `GET /api/sms/{id}` again.

## Scope
In:
- Find why the API and the database disagree, and fix it.

Out:
- Push notifications or webhooks to the customer.

## Acceptance criteria
- [ ] A failing test first: send, receipt, lookup returns `DELIVERED`.
- [ ] Same for a failed receipt (`UNDELIV`): lookup returns `FAILED` with the reason.
- [ ] Characterisation tests from task 04 updated only where they pinned this exact bug, with the change called out in the commit message.
