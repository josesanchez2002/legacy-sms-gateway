# 07. Thread count grows with every SMS sent

Type: thread leak. Difficulty: medium.

## Context
Ops report: "The JVM thread count climbs all day and never comes down. After a busy day the process runs out of native threads and dies."

## How to reproduce
```bash
PID=$(pgrep -f sms-gateway)
jcmd $PID Thread.print | grep -c '"pool-'
for i in $(seq 1 20); do
  curl -s -o /dev/null -H 'Content-Type: application/json' -XPOST localhost:8080/api/sms -d '{"to":"+61400111222","text":"hi"}'
done
jcmd $PID Thread.print | grep -c '"pool-'
```

## Scope
In:
- Find what creates the threads and why they never end.
- Fix it so the number of threads used for this work is fixed and owned by the application, and is shut down cleanly when the app stops.

Out:
- Changing what is logged when a receipt arrives.

## Acceptance criteria
- [ ] A test that sends N messages and asserts the live thread count does not grow with N.
- [ ] The test fails before your fix.
- [ ] Stopping the application leaves no threads from this code running.
