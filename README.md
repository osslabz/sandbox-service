# sandbox-service

A scratch Spring Boot service for trying out observability and persistence wiring. It exposes a
small REST API over one JPA entity so there is HTTP traffic and SQL to look at: Actuator,
OpenTelemetry tracing, Micrometer on Hibernate and on the datasource, datasource-proxy SQL
logging, Caffeine caching, Zalando Logbook request logging and springdoc for the Swagger UI.

## Running

Needs Docker and a JDK 25. `spring-boot-docker-compose` starts the Postgres from `compose.yml`,
and Flyway creates the `person` table with three rows of seed data.

```
./mvnw spring-boot:run
```

The service listens on 8091 and `/` redirects to the Swagger UI.

```
curl http://localhost:8091/api/person/all
```

## State

Scratch, and unfinished. Last touched in October 2025, no tests, no releases, and nothing
published to a Maven repository. Read it as a wiring example, not as a service to depend on.
