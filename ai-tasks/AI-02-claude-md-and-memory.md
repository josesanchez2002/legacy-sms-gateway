# AI-02. Make CLAUDE.md yours, and learn how Claude reads it

Area: context. Depends on: AI-01.

## Context
CLAUDE.md is loaded into every session. It is the cheapest way to stop repeating yourself, and the easiest way to waste context if it grows into an essay. The repo already has one, written for you, not by you.

## Scope
In:
- In a scratch copy of the repo, run `/init` and compare what Claude generates with the existing CLAUDE.md. Keep what is better.
- Use `/memory` to see which memory files are loaded and from where (project vs your user folder).
- Put personal preferences (tone, "explain why") in your user-level file, project rules in the repo file.
- Add three rules from your own experience.

Out:
- Long architecture docs inside CLAUDE.md. Link to them instead.

## Acceptance criteria
- [ ] CLAUDE.md is under about 150 lines and every command in it runs.
- [ ] Ask in a fresh session "what rules must you follow in this repo?" and its answer matches the file.
- [ ] A short note in `notes/agent-log.md`: what `/init` found that you missed, and what it got wrong.

Docs: https://code.claude.com/docs/en/memory
