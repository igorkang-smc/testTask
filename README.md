# Test Task API

A Spring Boot 3 REST service for managing members, orders, and payments. The application exposes a simple CRUD-style API, persists data in an in-memory H2 database, and generates OpenAPI/Swagger documentation automatically.

## Technology Stack
- Java 21, Spring Boot 3.2
- Spring Data JPA with Hibernate and H2 (in-memory)
- Bean Validation (Jakarta Validation)
- Springdoc OpenAPI 2 for Swagger UI

## Prerequisites
- JDK 21+
- Executable Gradle wrapper (`./gradlew` ships with this repo)
- Docker (optional, for container builds)

## Running Locally
```bash
./gradlew bootRun
```
The service starts on `http://localhost:8080`.

### API Documentation
- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- Raw OpenAPI JSON: `http://localhost:8080/v3/api-docs`

### H2 Database Console
- Console URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: *(leave blank)*

## Sample Requests
```bash
# Create a member
curl -X POST http://localhost:8080/api/members \
  -H 'Content-Type: application/json' \
  -d '{"name":"Alice","email":"alice@example.com"}'

# Create an order for member 1
curl -X POST http://localhost:8080/api/orders \
  -H 'Content-Type: application/json' \
  -d '{"memberId":1,"totalAmount":199.99}'

# Fetch all orders for a member
curl "http://localhost:8080/api/orders?memberId=1"
```
All endpoints, payloads, and response schemas are documented in the Swagger UI.

## Building a JAR
```bash
./gradlew bootJar
```
The runnable artifact is created at `build/libs/*.jar`.

## Running Tests
```bash
./gradlew test
```
Tests require internet access the first time Gradle downloads the wrapper distribution and dependencies.

## Docker
Build and run the container using the supplied multi-stage Dockerfile:
```bash
# Build image
docker build -t testtask .

# Run container
docker run --rm -p 8080:8080 testtask
```
Once the container starts, the API and Swagger UI are available at the same URLs as the local run (`http://localhost:8080`).

## Project Layout
```
src/main/java/com/example/testtask
├── api/                # REST controllers and DTOs
├── config/             # OpenAPI configuration
├── domain/             # Entity and enum definitions
├── repository/         # Spring Data repositories
└── service/            # Domain services / business logic
```
Configuration is in `src/main/resources/application.yml`.

## Troubleshooting
- **Gradle download blocked**: set `GRADLE_USER_HOME=.gradle` when running commands, or pre-populate dependencies in an environment with network access.
- **Port already in use**: stop the conflicting process or change `server.port` in `application.yml`.
- **Swagger UI 404**: ensure the application started successfully and you are using the `/swagger-ui/index.html` path.

## Next Steps
- Extend domain models and controller validations as business rules evolve.
- Add integration tests around critical flows (member creation → order → payment).
- Tune the Docker image (e.g., using layered jars) if faster rebuilds are required.
