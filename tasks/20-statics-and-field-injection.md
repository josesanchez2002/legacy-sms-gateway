# 20. Static singletons, static helpers and field injection

Type: refactor. Difficulty: medium.

## Context
The carrier client is a hand-made singleton, the database is reached through a static holder that Spring fills in at startup, and controllers use field injection. This makes the code hard to test without starting the whole application, and impossible to swap the carrier in a unit test.

## Scope
In:
- Turn the singleton and the static holder into Spring beans.
- Constructor injection everywhere in the legacy package.
- An interface for the carrier client, so tests can use a fake.

Out:
- Moving to a new package structure (fine to do after, as its own commit).

## Acceptance criteria
- [ ] No `getInstance()`, no static `DataSource`, no field `@Autowired` remain.
- [ ] At least one unit test of the send logic runs without a Spring context, using a fake carrier.
- [ ] All existing tests pass unchanged.
