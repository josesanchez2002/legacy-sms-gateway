# 23. Dead code and a broken data class

Type: clean-up and bug. Difficulty: easy.

## Context
There are methods nobody calls, and `SmsRecord` has public mutable fields and an `equals` that breaks a Java contract. Putting two equal records in a `HashSet` gives a surprising result.

## Scope
In:
- Remove unused code. Prove each piece is unused before deleting.
- Fix `SmsRecord` so it is safe to use in collections. Consider whether it should be immutable.

Out:
- Renaming public API fields.

## Acceptance criteria
- [ ] A failing test first: two records with the same id behave as one in a `HashSet`.
- [ ] Each deletion is listed in the commit message with how you knew it was unused.
- [ ] No public mutable fields remain on data classes.
