# AI-11. MCP basics: connect one tool

Area: integrations. Depends on: AI-03. Prepares for building your own MCP server (plan day Fri 18 Dec).

## Context
MCP (Model Context Protocol) lets Claude Code call tools outside your repo: GitHub, a database, a browser. You add servers with `claude mcp add`, at local, project (`.mcp.json`, committed) or user scope, and check them with `/mcp`.

## Scope
In:
- Add one free MCP server. A good choice: the GitHub MCP server, so Claude can read your issues (you can turn the kata issue files into GitHub issues first).
- Keep any token out of Git: use `${VAR}` expansion in `.mcp.json` or local scope.
- Ask Claude to pick the next fix-it issue from GitHub and plan it.
- Write down what tools the server exposes and which ones you would not allow.

Out:
- Servers that need payment or send your code to a third party you have not checked.

## Acceptance criteria
- [ ] `/mcp` shows the server connected.
- [ ] Claude reads a GitHub issue through MCP and quotes its acceptance criteria.
- [ ] No token appears in any committed file (`git grep` check).
- [ ] Notes on which tools you allowed or denied and why.

Docs: https://code.claude.com/docs/en/mcp
