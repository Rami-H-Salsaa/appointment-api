# Appointment API

A REST API for managing medical appointments, built with Spring Boot as a
hands-on learning project.

## Tech stack

- Java 21
- Spring Boot 4.2.1 (Spring Web, Spring Data JPA, Bean Validation, Actuator)
- PostgreSQL 17 (via Docker)
- Maven (Wrapper included)
- JUnit 5 / MockMvc for tests

## Current status

- `GET /appointments` – list all appointments
- `GET /appointments/{id}` – get one appointment (404 as Problem Detail)
- `POST /appointments` – create an appointment, with validation
  (`@NotBlank`, `@NotNull`, `@Positive`); invalid input returns
  `400 Bad Request`
- `GET /actuator/health` – health check
- PostgreSQL runs in Docker and the application connects to it;
  persisting appointments via JPA entities is the next step
- 4 MockMvc tests covering the controller

## Run locally

Start PostgreSQL in Docker:

```bash
docker run --name appointment-db \
  -e POSTGRES_DB=appointmentdb \
  -e POSTGRES_PASSWORD=postgres \
  -p 5432:5432 -d postgres:17
```

Then start the application:

```bash
./mvnw spring-boot:run
# Windows: mvnw.cmd spring-boot:run
```

The API is available at `http://localhost:8080/appointments`.

The database password can be overridden with the `DB_PASSWORD`
environment variable.

## Tests

```bash
./mvnw test
```

## Roadmap

- JPA entity and repository for appointments
- DTOs, update and delete endpoints
- Flyway migrations and OpenAPI documentation
- Spring Security with JWT
- Docker Compose and CI/CD

All sample data is fictional – no real patient data.