# CLAUDE.md

Guidance for Claude Code (and any AI agent) working in this repository.
Read this whole file before making changes.

## What this project is

An SMS gateway service, refactored from a legacy kata into a clean Spring Boot
service. It is a personal learning and reference project. Correctness and
readable code matter more than speed or cleverness.

## Stack

- Java 21, Spring Boot 4.2 (Spring MVC, JDBC, Actuator)
- H2 in-memory database for now (no Docker needed). Postgres and Testcontainers come back later.
- Flyway for all schema changes
- Maven, We assume that we have a global maven installed and it is on the PATH: `mvn`.
- JUnit 5, AssertJ, Mockito
- GitHub Actions for CI

## Commands

| Task | Command |
|---|---|
| Build and run all tests | `mvn verify` |
| Run one test class | `mvn test -Dtest=FlywayMigrationTest` |
| Run the app | `mvn spring-boot:run` |
| Health check | `curl localhost:8080/actuator/health` |

Tests use the in-memory H2 database, so no Docker is needed. Data is lost on
every restart. The H2 console is at http://localhost:8080/h2-console
(JDBC URL `jdbc:h2:mem:smsgateway`, user `sa`, no password).

## Project layout

```
src/main/java/dev/josesanchez/smsgateway/   application code
src/main/resources/application.yml          config (env vars override defaults)
src/main/resources/db/migration/            Flyway migrations
src/test/java/...                           tests
src/main/java/.../legacy/                   deliberately bad legacy code (the kata)
tasks/                                      one file per problem to fix in legacy/
```

Package by feature as the code grows (for example `message/`, `carrier/`),
each with its controller, service and repository. No `utils` grab-bag package.

## The legacy package

`dev.josesanchez.smsgateway.legacy` is intentionally messy: Java 6/7 style,
leaks, swallowed errors, no real tests. It is the kata. Work on it one task
from `tasks/` at a time. Do not fix problems outside the task in hand, and do
not tell me the answer to a task unless I ask for it; point me at where to
look instead. `FakeCarrierController` is a test stand-in, not part of the kata.

## Coding conventions

- Constructor injection only. No field `@Autowired` in main code, no static
  singletons.
- Keep methods short (aim for under 20 lines) and classes single-purpose.
- Configuration lives in `application.yml` and is bound with
  `@ConfigurationProperties`. No hard-coded URLs, credentials or timeouts.
- Use SLF4J logging with parameters (`log.info("Sent {}", id)`), never string
  concatenation and never `System.out`.
- Do not swallow exceptions. No empty catch blocks, no `catch (Exception e)`
  unless it rethrows or translates with the cause attached.
- Prefer records for immutable data (DTOs, events).
- Names say what things are: `SmsMessageRepository`, not `SmsDao2`.

## Database and Flyway rules

- Every schema change is a new migration: `V<n>__<verb>_<what>.sql`, for
  example `V2__add_sms_message_sender.sql`. Use the next free number.
- Never edit a migration that has been committed. Fix forward with a new one.
- Name constraints and indexes explicitly (`chk_`, `idx_`, `fk_` prefixes).
- `spring.jpa.hibernate.ddl-auto` must never create or update the schema.

## Testing rules

- Every behaviour change comes with a test. Bug fixes start with a failing test.
- While refactoring legacy code, behaviour must not change: write a
  characterisation test first, then refactor under it.
- Unit tests for logic (no Spring context). `@SpringBootTest` with
  the in-memory database only for wiring, SQL and end-to-end paths.
- Do not delete, skip or weaken an existing test to make the build pass.
- Run `./mvnw verify` before saying a task is done, and report the result
  honestly, including skipped tests.
- Consider do happy and not happy path for unit tests
- Each test should start with "should..."
- Try to mock dependencies.
- Test for expected exceptions

## How to work with me (Jose)

- Before writing code for anything bigger than a small fix, give a short plan
  (files to touch, approach, tests) and wait for my OK.
- Keep each change small enough to review in a few minutes: one concern per
  commit, with a clear message.
- Explain non-obvious choices in one or two sentences. I am using this project
  to learn, so tell me why, not only what.
- If something in this file is wrong or out of date, say so instead of working
  around it.

## Ask before you do any of these

- Adding, removing or upgrading a dependency or plugin.
- Creating or editing a Flyway migration.
- Changing the CI workflow or anything under `.github/`.
- Changing a public API (endpoint path, request or response shape).
- Deleting files, or moving more than a few files at once.
- Any git operation other than `status`, `diff` and `log` (no commit, push,
  rebase, reset or branch delete unless I ask).
- Anything that costs money, calls an external service, or needs a secret.

## Never

- Commit secrets, `.env` files or real phone numbers.
- Disable or skip tests, or add `@Disabled`, to get a green build.
- Use `--force` on git or skip hooks.
- Claim something was run or tested when it was not.
