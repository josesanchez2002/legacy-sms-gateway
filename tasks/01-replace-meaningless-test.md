# 01. Replace the meaningless SmsManagerTest

Type: missing tests. Difficulty: easy.

## Context
`SmsManagerTest` is the only test for the legacy package. It passes, it shows up as "a test", and it proves nothing: the assertion would pass whatever `sendSms` did. Tests like this make coverage numbers lie.

## Scope
In:
- Work out what the existing test actually checks (and what it does not).
- Replace it with tests that would fail if the behaviour they name changed.

Out:
- Changing `SmsManager` itself.

## Acceptance criteria
- [ ] Every test method has at least one assertion about the result of the code under test, not about the test's own objects.
- [ ] Each test name says the behaviour it checks.
- [ ] Mutation check: change one line of the validation logic by hand; at least one test goes red. Revert.
- [ ] `./mvnw verify` passes.
