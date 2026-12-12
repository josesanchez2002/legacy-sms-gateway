# AI-14. Run Claude from a script (headless)

Area: automation. Depends on: AI-09.

## Context
`claude -p "<prompt>"` runs one prompt without the interactive UI and prints the result. That lets you wire Claude into scripts, for example a local pre-push review. With Pro it uses your plan's limits, so keep it small.

## Scope
In:
- `scripts/ai-review.sh`: runs the `code-reviewer` agent on `git diff main` with `claude -p` and writes the result to `reviews/`.
- Pipe the diff in (`git diff main | claude -p ...`) and pass only read tools with `--allowedTools`, so it cannot edit files.
- Do not use `--bare`: bare mode ignores your Pro login and needs an API key (which costs money).
- Optional: call it from a Git pre-push hook that only warns, never blocks.

Out:
- Running Claude in GitHub Actions. That needs an API key and costs money; note it as a later option instead.

## Acceptance criteria
- [ ] `./scripts/ai-review.sh` produces a review file for the current branch.
- [ ] The script fails clearly if Claude is not signed in.
- [ ] Running it does not change any tracked file (`git status` clean afterwards, except the review).

Docs: https://code.claude.com/docs/en/headless
