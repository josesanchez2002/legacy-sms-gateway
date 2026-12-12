# AI-06. Agent-written tests, human-checked

Area: testing. Depends on: AI-05. Uses fix-it tasks 01 to 05.

## Context
Agents write tests fast. They also write tests that pass for the wrong reason: asserting on mocks, copying the bug into the expected value, or testing nothing (see task 01). Reviewing AI tests is a skill of its own.

## Scope
In:
- Write the tests for task 02 yourself. Let Claude write the tests for task 03.
- For every Claude-written test, break the code it claims to cover and check the test goes red.
- Ask Claude to review your tests for task 02, and you review its tests for task 03.

Out:
- Adding a mutation-testing tool (PIT) unless you ask before adding the dependency. Doing it by hand is the point here.

## Acceptance criteria
- [ ] Tasks 02 and 03 meet their own acceptance criteria.
- [ ] A table in `notes/agent-log.md`: each Claude test, did it go red when the code broke (yes/no), what you changed.
- [ ] At least one weak test found and fixed.
