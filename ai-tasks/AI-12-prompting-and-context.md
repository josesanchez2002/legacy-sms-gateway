# AI-12. Prompting and context management experiments

Area: learning. Depends on: AI-05.

## Context
Most bad agent output comes from vague prompts or a context window full of old, unrelated work. Small experiments teach this faster than reading about it.

## Scope
In:
- Same task (for example task 15), three prompts: vague ("fix long messages"), specific (link the task file, say "test first, ask before changing config"), and specific with an example test. Run each in a fresh session (`/clear`) and compare.
- Watch context: use `/context` during a long session, then try `/compact` and `/clear`, and note how answers change.
- Try "think hard" style prompting on a hard task (19) vs a plain prompt.

Out:
- Committing any of the experimental code. Use a scratch branch and throw it away.

## Acceptance criteria
- [ ] A table in `notes/prompting.md`: prompt, what it did, time, how much you had to correct.
- [ ] Three rules you will follow from now on, each backed by one of the experiments.
