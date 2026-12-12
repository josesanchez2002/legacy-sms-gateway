# 25. Bring the code up to modern Java

Type: refactor. Difficulty: easy to medium.

## Context
The legacy package is written like Java 6/7: raw collection types, anonymous inner classes, `java.util.Date`, `SimpleDateFormat`, `StringBuffer`, a deprecated `URL` constructor. The project runs on Java 21.

## Scope
In:
- Generics instead of raw types, lambdas or method references where they read better, `java.time` instead of `Date`, records for immutable data where it fits.
- Fix every compiler warning in the legacy package (`-Xlint:all` helps).

Out:
- Virtual threads, pattern matching for the sake of it. Readability first.

## Acceptance criteria
- [ ] `./mvnw compile` with `-Xlint:all` shows no warnings from the legacy package.
- [ ] No `java.util.Date`, `SimpleDateFormat`, raw types or `StringBuffer` remain.
- [ ] All tests pass unchanged.
- [ ] Do this last, or in pieces after each area is covered by tests.
