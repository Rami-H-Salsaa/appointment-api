# Appointment API – your Spring Boot learning project

Starter project for day 1 of your 4-week learning plan (Sunday, 20 December 2026).
Spring Boot 4.2.1, Java 21, Maven Wrapper – you only need a JDK 21+.
All code is in English.

## Your 90 minutes today

1. **30 min learn:** First lessons at Spring Academy (link in the learning plan PDF).
2. **30 min build:** Start the project and call the endpoints (see below).
   Read `AppointmentController` and `AppointmentService` while you do – that is all there is so far.
3. **30 min test & commit:** Run the tests, then `git init` and commit everything. Done for today.

## Run in IntelliJ

1. Unzip the starter package.
2. In IntelliJ: **File → Open** and select the unzipped `appointment-api` folder.
3. Wait until Maven has finished loading.
4. Open the class `AppointmentApiApplication` and click the green ▶ button next to it.
5. Then open in your browser: `http://localhost:8080/appointments`

## Run from the terminal

```bash
./mvnw spring-boot:run
# Windows: mvnw.cmd spring-boot:run
```

Then in your browser or with curl:

```bash
curl http://localhost:8080/appointments
curl http://localhost:8080/appointments/1
curl http://localhost:8080/appointments/999   # 404 as Problem Detail
curl http://localhost:8080/actuator/health
```

## Tests

In IntelliJ: right-click `AppointmentControllerTest` → **Run**.
Or from the terminal:

```bash
./mvnw test
```

## What is intentionally missing (comes in the learning plan)

- Week 1: POST/PUT/DELETE, DTOs with validation, PostgreSQL + Flyway instead of
  the in-memory list in `AppointmentService`, OpenAPI
- Week 2: JPA depth, transactions, paging
- Week 3: Spring Security + JWT, SonarQube, Skills101 certificate
- Week 4: Docker, CI/CD, README with diagram, interview preparation

The sample data is made up (John Doe) – no real patient data.
