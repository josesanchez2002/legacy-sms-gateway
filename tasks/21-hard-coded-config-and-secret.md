# 21. Hard-coded configuration and a secret in source code

Type: refactor and security. Difficulty: easy to medium.

## Context
Carrier URL, timeouts, the 160 limit, the default country code and an API key are all written into Java classes. Changing any of them needs a rebuild, and the key is now in Git history.

## Scope
In:
- Move every one of these into `application.yml`, bound to a typed properties class, with environment-variable overrides.
- The API key must come from an environment variable with no real default.
- Write down how you would handle a key that has already been committed (rotation, history), even though this one is fake.

Out:
- A secrets manager.

## Acceptance criteria
- [ ] Searching `src/main/java` for the old URL, timeout values and key finds nothing.
- [ ] Missing required config fails startup with a clear message.
- [ ] A test shows an overridden timeout is used.
- [ ] Notes cover what to do about a leaked secret.
