# AI-10. A review loop for every fix

Area: workflow. Depends on: AI-09. Same as kata section D, now with a real reviewer.

## Context
The resume line is "used an AI agent as a code reviewer". That needs evidence: saved reviews and your verdict on each one.

## Scope
In:
- After each fix-it task, before committing, run `code-reviewer` on the diff.
- Save the output to `reviews/NN-<task>.md`, then add a Verdict section: each finding valid, wrong or nit, and anything it missed.
- After five reviews, write `docs/agent-review-summary.md`: what it is good at, bad at, and what you changed in the prompt or standards.

Out:
- Letting the reviewer apply its own suggestions.

## Acceptance criteria
- [ ] At least five review files with verdicts.
- [ ] At least one case where the reviewer was wrong, and one where it caught something you missed.
- [ ] The summary has numbers (findings, valid, wrong, missed).
