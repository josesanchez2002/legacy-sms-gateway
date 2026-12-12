# 06. App hangs after a handful of lookups for unknown messages

Type: resource leak. Difficulty: medium.

## Context
Support report: "After clients poll for a few message ids that don't exist, every request starts hanging for 30 seconds, then fails. Even `/actuator/health` stops answering. A restart fixes it."

## How to reproduce
```bash
for i in $(seq 1 12); do
  curl -s -m 3 -o /dev/null -w "%{http_code} " localhost:8080/api/sms/00000000-0000-0000-0000-00000000000$((i % 10))
done
curl -m 3 localhost:8080/actuator/health
```

## Scope
In:
- Find the cause. Spring Boot's connection pool has a setting that logs where a leaked resource was taken; turning it on is a good first step.
- Fix it, and check other database code in the legacy package for the same pattern.

Out:
- Rewriting the data access layer (that comes later).

## Acceptance criteria
- [ ] A test that performs more lookups of unknown ids than the pool size, then a normal request, and passes within a few seconds.
- [ ] That test fails on the code before your fix.
- [ ] Every JDBC resource in the legacy package is released on every path, including exceptions.
- [ ] Your write-up in `notes/` says how you found it.
