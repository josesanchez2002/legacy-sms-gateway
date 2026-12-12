# AI-07. Hooks: make the rules automatic

Area: automation. Depends on: AI-03.

## Context
CLAUDE.md rules are requests; Claude may forget them. Hooks are shell commands Claude Code always runs at set points (before a tool runs, after a file edit, when it needs your input). A hook that exits with code 2 blocks the action and its error message goes back to Claude.

## Scope
In:
- `PostToolUse` hook on `Edit|Write`: compile after Java edits (`./mvnw -q compile`) so Claude sees errors at once.
- `PreToolUse` hook on `Edit|Write`: block edits to committed Flyway migrations (`db/migration/V1__*`) and to `.env` files, with a clear message.
- `Notification` hook in your user settings: a desktop notification when Claude is waiting for you.
- Check them with `/hooks`. Put the scripts in `.claude/hooks/`.

Out:
- Hooks that call paid services or send data off your machine.

## Acceptance criteria
- [ ] Asking Claude to edit V1 is blocked by the hook, and Claude reports the hook's reason.
- [ ] A deliberate compile error in an edit is reported back to Claude in the same turn.
- [ ] You get a notification when Claude asks for permission.
- [ ] Hook scripts are committed and each has a comment saying what it does.

Docs: https://code.claude.com/docs/en/hooks-guide, https://code.claude.com/docs/en/hooks
