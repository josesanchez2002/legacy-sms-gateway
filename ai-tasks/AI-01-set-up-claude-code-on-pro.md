# AI-01. Set up Claude Code on Claude Pro, with no surprise costs

Area: setup. Do first.

## Context
Claude Pro includes Claude Code. Usage shares one five-hour limit and one weekly limit with claude.ai chat. The two ways to end up paying extra are an `ANTHROPIC_API_KEY` in your environment (Claude Code then bills the API instead of your plan) and accepting API credits or usage credits when you hit a limit.

## Scope
In:
- Install Claude Code, sign in with your Pro account (`claude auth login`).
- Check `echo $ANTHROPIC_API_KEY` is empty in every shell you use.
- Run `/status` and find where it shows your plan and remaining usage.
- Write `notes/ai-usage.md`: how you will spend limits (plan mode and small tasks first, `/clear` between tasks).

Out:
- API keys, Console billing, Claude Code GitHub Actions (those need API credits).

## Acceptance criteria
- [ ] `/status` shows you signed in on the Pro plan, not an API key.
- [ ] No `ANTHROPIC_API_KEY` set anywhere (shell profile, IDE, `.env`).
- [ ] `notes/ai-usage.md` says what you do when you hit the five-hour limit (answer: stop and wait, decline credits).

Docs: https://support.claude.com/en/articles/11145838
