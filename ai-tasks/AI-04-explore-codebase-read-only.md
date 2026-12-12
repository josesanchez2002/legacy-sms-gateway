# AI-04. Map the legacy code with Claude, read-only

Area: understanding code. Depends on: AI-02.

## Context
The first thing most engineers use an agent for is "explain this code to me". It is also where wrong answers are easiest to believe. This task trains you to use Claude as a guide and then check what it says.

## Scope
In:
- In plan mode, ask Claude to describe the three request flows (send, receipt, status) and draw them as a Mermaid diagram.
- Pick five concrete claims from its answer and check each against the code yourself.
- Ask it, in a separate session, about the same flow with a slightly different prompt. Compare answers.

Out:
- Asking it to list the bugs. That would spoil the fix-it tasks in `tasks/`. Find them yourself first.

## Acceptance criteria
- [ ] `docs/legacy-flows.md` with the diagram, corrected by you where Claude was wrong.
- [ ] Five claims checked, each marked right or wrong, with the file and line you used.
- [ ] One line on how the two sessions' answers differed.
