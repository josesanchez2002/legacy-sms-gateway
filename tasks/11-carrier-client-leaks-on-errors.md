# 11. Carrier client leaks connections on errors

Type: resource leak. Difficulty: medium.

## Context
When the carrier is having a bad day (lots of HTTP 500s), the number of open sockets on the gateway host keeps rising. The happy path looks fine.

## How to investigate
Send 50 messages to a number ending in `0000` and watch open file descriptors: `ls /proc/<pid>/fd | wc -l` on Linux, or `lsof -p <pid> | wc -l` on macOS.

## Scope
In:
- Every stream and connection opened in `CarrierConnection`, on every path: success, HTTP error, exception.
- Also check the old resend method in `SmsManager` for the same kind of problem.

Out:
- Replacing `HttpURLConnection` with another HTTP client (fine as a later task).

## Acceptance criteria
- [ ] Every resource opened in the carrier client is closed on all three paths.
- [ ] Open file descriptors do not grow after 50 failed sends (note before and after numbers).
- [ ] A unit test with a stubbed failing carrier still passes.
