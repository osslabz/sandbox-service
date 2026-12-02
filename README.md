# sandbox-service

[![License](https://img.shields.io/github/license/osslabz/sandbox-service)](LICENSE)

Spring Boot scratch service for trying out observability and persistence wiring. It serves a small
REST API over one JPA entity, so there is HTTP traffic and SQL to look at. Around it: Actuator,
OpenTelemetry tracing, Micrometer metrics for Hibernate and the datasource, datasource-proxy SQL logging,
Caffeine caching, Logbook request logging and a Swagger UI.

## Running

Needs Docker and a JDK 25. `spring-boot-docker-compose` starts the Postgres from `compose.yml`,
and Flyway creates the `person` table with three rows of seed data.

```bash
./mvnw spring-boot:run
```

The service listens on 8091 and `/` redirects to the Swagger UI.

```bash
curl http://localhost:8091/api/person/all
```

## Scope

Use it as a wiring example. It has no tests and is not published to a Maven repository.

## License

Apache License 2.0, see [LICENSE](LICENSE).
