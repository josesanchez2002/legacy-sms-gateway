# 19. Shared state that is not safe across threads

Type: concurrency bug. Difficulty: hard.

## Context
Under load, timestamps in the logs are sometimes garbage, and very rarely the app throws exceptions that never happen in a single-user test. Several classes share mutable state between request threads using types that are not designed for it.

## Scope
In:
- Find every static or shared mutable field in the legacy package and decide, for each, whether it is safe.
- Fix the unsafe ones. Removing shared state is often better than locking it.
- Write at least one concurrent test that fails (or fails often) before the fix.

Out:
- Tasks 08, 09 and 10 if you already fixed them; reference them instead.

## Acceptance criteria
- [ ] A list in `notes/` of every shared mutable field, with "safe / fixed / removed" and why.
- [ ] A concurrent test (for example 50 threads formatting dates or sending messages) that is green after the fix.
- [ ] No `SimpleDateFormat`, `HashMap` or `ArrayList` shared across threads without protection.
