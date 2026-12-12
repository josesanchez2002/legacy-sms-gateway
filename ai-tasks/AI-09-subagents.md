# AI-09. Subagents: a reviewer, a test writer and a leak hunter

Area: agents. Depends on: AI-08.

## Context
A subagent is a Markdown file in `.claude/agents/` with its own prompt, tool list and model. It works in its own context window and returns only a summary, which keeps your main session clean. Restricting its tools is how you make a reviewer that cannot edit.

## Scope
In:
- `code-reviewer`: tools `Read, Grep, Glob` and read-only git via Bash; reviews the current diff against `docs/STANDARDS.md` (kata issue 03); never edits.
- `test-writer`: writes tests only under `src/test`; must run them and report results honestly.
- `leak-hunter`: read-only plus Bash for `jcmd`; uses the `leak-check` skill; reports evidence (numbers, stack traces), not fixes.
- Try each three ways: automatic (from its description), by name in a prompt, and with an @-mention.
- Try `model: haiku` vs `inherit` for the reviewer and note the difference in quality and usage.

Out:
- Agent teams or many agents working in parallel (later, after the basics).

## Acceptance criteria
- [ ] Three files in `.claude/agents/`, each with a clear `description` and the smallest tool list that works.
- [ ] Asking `code-reviewer` to "just fix it" fails because it has no edit tools.
- [ ] `leak-hunter` reproduces the symptom of task 08 with numbers.
- [ ] Notes on the Haiku vs inherited model comparison.

Docs: https://code.claude.com/docs/en/sub-agents
