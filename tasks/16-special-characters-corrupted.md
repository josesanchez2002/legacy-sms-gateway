# 16. Special characters are corrupted on the way to the carrier

Type: bug. Difficulty: medium.

## Context
Customer report: "We sent `Fish & chips 2+2` and the phone got `Fish `." The gateway's own database has the right text, so the damage happens when it talks to the carrier.

## Scope
In:
- Find how the request to the carrier is built and why some characters are lost or changed.
- Check the receipt parsing for the same kind of problem.
- Prove it with a test that captures exactly what the carrier received (a stub carrier, or WireMock if you add it; ask before adding a dependency).

Out:
- Unicode/emoji SMS encoding rules.

## Acceptance criteria
- [ ] Failing test first: text with `&`, `+`, `=`, `%` and a space arrives at the carrier unchanged.
- [ ] A receipt whose values contain `+` or `=` is parsed correctly.
- [ ] The fake carrier is not changed to make the test pass.
