# AI-08. Write your own skills

Area: skills. Depends on: AI-02.

## Context
A skill is a folder with a `SKILL.md` (instructions plus a `description` in YAML front matter) and optional scripts. Claude loads it when the description matches the work, or you run it with `/skill-name`. Project skills live in `.claude/skills/<name>/SKILL.md`. Old `.claude/commands/*.md` files still work, but skills are the recommended form.

## Scope
In: three project skills.
- `characterise`: how to write a characterisation test in this repo (MockMvc, H2, the `// CHARACTERISATION:` comment, no production changes). Claude may load it on its own.
- `fix-task`: takes a task number as an argument, reads `tasks/<NN>-*.md`, and starts with a plan and a failing test. Set `disable-model-invocation: true` so only you start it.
- `leak-check`: steps and a small script to start the app, drive load with `curl`, and capture thread counts and a class histogram with `jcmd`. Include the script as a supporting file.

Out:
- Putting the answers to fix-it tasks in any skill.

## Acceptance criteria
- [ ] `/fix-task 07` starts a plan for task 07 that begins with a failing test.
- [ ] Asking "add a characterisation test for the status endpoint" loads `characterise` without you naming it (check that it was used).
- [ ] `/leak-check` produces before and after numbers for task 07.
- [ ] Each `SKILL.md` is short, and its `description` says when to use it.

Docs: https://code.claude.com/docs/en/skills
