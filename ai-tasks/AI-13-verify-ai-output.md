# AI-13. Catch the agent being wrong

Area: learning. Ongoing, alongside every task.

## Context
Agents state wrong things with confidence: a method that does not exist in Spring Boot 4, a test it says it ran, a "fixed" leak that only moved. The skill employers want is catching this, not avoiding the tool.

## Scope
In:
- Keep a running "caught it" list in `notes/agent-log.md`: what it claimed, how you checked, what was true.
- For each fix, check its claims with evidence: run the tests yourself, re-run the reproduce steps from the task file, read the docs for any API you have not seen before.
- At least once, ask it "how sure are you, and how could I check?" and compare with what you find.

Out:
- Trusting "all tests pass" without seeing the output yourself.

## Acceptance criteria
- [ ] At least five entries in the "caught it" list by the end of the kata.
- [ ] Every fix-it task closed with your own run of its reproduce steps, not only Claude's.
- [ ] One interview-ready story (situation, what the agent did, how you caught it, outcome).
