# AI-05. Plan first, then let it code: fix one leak together

Area: workflow. Depends on: AI-03. Uses fix-it task 06.

## Context
"Plan, review the plan, then implement" is the core loop of agent work. A five-minute plan review catches wrong approaches before they cost an hour of code review.

## Scope
In:
- Find the cause of task 06 yourself first, and write your own one-paragraph plan.
- Then start a session in plan mode (`/plan` or Shift+Tab), point Claude at `tasks/06-...md`, and ask for a plan that starts with a failing test.
- Compare its plan with yours. Push back on at least one point before approving.
- Approve with manual edit approval, and read each edit as it happens.

Out:
- Letting it fix anything outside task 06, even if it notices other problems. Tell it to list them instead.

## Acceptance criteria
- [ ] Task 06's acceptance criteria are met.
- [ ] Your plan, Claude's plan and the differences are saved in `notes/agent-log.md`.
- [ ] The failing test was committed (or at least run) before the fix.
- [ ] You can explain the fix without looking at the diff.
