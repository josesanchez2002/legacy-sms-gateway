# 10. Per-thread audit trail grows forever

Type: memory leak. Difficulty: medium.

## Context
`AuditTrail` keeps a buffer per worker thread "for troubleshooting". Web server threads are pooled and reused, so the buffer for each thread outlives the request that wrote to it. After a load test each Tomcat worker holds megabytes of old audit text, and one request's audit shows up when another request dumps it.

## Scope
In:
- Find out who reads the audit trail and what it is actually for.
- Decide whether it should exist at all, given there will be structured logging (task 22).
- If it stays, make it scoped to one request and released at the end of that request, even when the request fails.

Out:
- Building a real audit log table.

## Acceptance criteria
- [ ] A test running many requests on a small, fixed thread pool shows per-thread audit data does not grow with the number of requests.
- [ ] One request never sees another request's audit entries.
- [ ] If you removed it, the commit message says why nothing depended on it.
