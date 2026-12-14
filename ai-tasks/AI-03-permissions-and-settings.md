# AI-03. Permissions: let it build, stop it pushing

Area: safety. Depends on: AI-01.

## Context
Approving every `./mvnw` call is tiring, so people start approving everything without reading. Better: allow the safe, repetitive commands and deny the dangerous ones in `.claude/settings.json`, so prompts only appear when they matter.

## Scope
In:
- Project `.claude/settings.json` (committed): allow `./mvnw` commands and read-only git (`status`, `diff`, `log`); deny `git push`, `git reset --hard`, reading `.env` files.
- `.claude/settings.local.json` for personal overrides, and make sure Git ignores it.
- Try each permission mode with Shift+Tab (manual, accept edits, plan) on a tiny change and write one line on when you would use each.
- Read about prompt injection: anything Claude reads (a file, a web page, an error message) can contain instructions. Note one place in this project where that could happen.

Out:
- Bypass-permissions mode on your own machine.

## Acceptance criteria
- [-] `./mvnw verify` runs without a prompt; `git push` is refused by the settings, not by you.
- [-] Asking Claude to read a dummy `.env` file is refused.
- [-] `settings.local.json` is in `.gitignore`.
- [-] Notes on the three modes and on prompt injection in `notes/agent-log.md`.

Docs: https://code.claude.com/docs/en/permissions, https://code.claude.com/docs/en/permission-modes, https://code.claude.com/docs/en/settings
