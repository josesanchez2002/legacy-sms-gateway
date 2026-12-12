# sms-gateway

A Spring Boot SMS gateway, built as a reference project for AI-assisted Java
development. It starts as a deliberately bad legacy service that gets fixed
and refactored one task at a time.

## Run it

Needs Java 21 only (in-memory H2 database, no Docker).

```bash
./mvnw verify                 # build and run all tests
./mvnw spring-boot:run        # start the app; Flyway migrates the database on startup
curl localhost:8080/actuator/health
curl -H 'Content-Type: application/json' -XPOST localhost:8080/api/sms -d '{"to":"+61400111222","text":"hello"}'
```

## The kata

- Legacy code: `src/main/java/dev/josesanchez/smsgateway/legacy/`
- What to fix: [`tasks/`](tasks/README.md), one file per problem
- Learning Claude Code on this repo: [`ai-tasks/`](ai-tasks/README.md)
- Fake carrier: numbers ending in `0000` fail, numbers ending in `9999` time out

## Status

- [x] Spring Boot 4.2 skeleton, Java 21, Maven wrapper
- [x] H2 in-memory database, Flyway `V1__create_sms_message.sql`
- [x] Legacy package with seeded problems, and task files
- [x] CLAUDE.md for AI agents
- [ ] Tasks 01 to 25
- [ ] AI tasks AI-01 to AI-15
- [ ] CI with GitHub Actions
- [ ] Postgres and Testcontainers (later)
