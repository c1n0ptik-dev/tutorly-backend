# Tutorly Backend

REST API for **Tutorly**, a platform that connects students with language tutors. This service handles accounts and authentication, tutor onboarding with certificate upload, transactional email, and the data behind the admin dashboard.

Built with Spring Boot 3 on Java 17, secured with stateless JWT authentication, and backed by Microsoft SQL Server (H2 for tests and staging).

---

## Contents

- [Features](#features)
- [Tech stack](#tech-stack)
- [Architecture](#architecture)
- [Getting started](#getting-started)
- [Configuration](#configuration)
- [API](#api)
- [Testing](#testing)
- [Docker](#docker)
- [CI/CD and code quality](#cicd-and-code-quality)
- [Project structure](#project-structure)
- [Roadmap](#roadmap)

---

## Features

- **Tutor sign-up.** A multipart request carries the profile and a PDF certificate. New tutors start in `PENDING` status until an admin verifies them.
- **Sign-in** with email and password. Both flows return a signed JWT (HS256).
- **Role-based identity.** Users are tutors, students or admins. Admins come in three levels: `SUPERADMIN`, `MODERATOR` and `SUPPORT_STAFF`, and each maps to its own granted authority.
- **Certificate storage** in S3-compatible object storage (IDrive e2) through the AWS SDK. Uploads are checked first: PDF only, under 5 MB.
- **Transactional email.** Tutors get a "pending verification" email right after sign-up. It is rendered from a Thymeleaf template and sent asynchronously, so the HTTP response doesn't wait on SMTP.
- **Admin statistics**: total, pending and verified tutor counts for the dashboard.
- **Consistent error responses** from a global exception handler, with sensible HTTP status codes (`400`, `404`, `409`, `500`).
- **Interactive API docs** via springdoc OpenAPI. The root URL redirects to Swagger UI.

## Tech stack

| Area | Technology |
| --- | --- |
| Language / runtime | Java 17 |
| Framework | Spring Boot 3.3 (Web, Validation, Data JPA, Security, Mail, Thymeleaf) |
| Auth | Spring Security, JJWT 0.11, BCrypt |
| Database | Microsoft SQL Server (prod), H2 (test / staging) |
| Mapping | MapStruct, Lombok |
| File storage | AWS SDK v2 S3 client against IDrive e2 |
| API docs | springdoc-openapi 2 (Swagger UI) |
| Build | Gradle 8.14 (wrapper included) |
| Quality | JUnit 5, MockMvc, JaCoCo, SonarQube |
| Delivery | Docker (multi-stage), GitLab CI |

## Architecture

The code is split into layers, and each layer talks to the next one through an interface. This keeps controllers thin and lets the persistence layer change without touching the business logic.

```
HTTP ─► Controller ─► Service (I*Service) ─► Repository (I*Repository) ─► Spring Data JPA ─► DB
                         │                         │
                         │                    Entity mappers
                         │                 (domain model ⇄ JPA entity)
                         ├─► ImageStorageService ─► S3 / IDrive e2
                         └─► EmailService ─► SMTP (Thymeleaf templates)
```

A few deliberate choices:

- **Domain models are separate from JPA entities.** `model/` holds plain domain objects (`User`, `Tutor`, `Student`, `Admin`). `repository/entity/` holds the persistence classes, and MapStruct converts between them. Services never see JPA annotations.
- **Single-table inheritance.** All user types live in one `users` table, told apart by a `user_type` discriminator column. Aggregate queries such as the admin statistics stay simple as a result.
- **Stateless security.** No server-side sessions. `JwtAuthenticationFilter` runs before Spring's username/password filter, validates the bearer token and fills the security context.

## Getting started

### Prerequisites

- JDK 17
- A SQL Server instance, or nothing at all if you run with the H2 `staging` profile
- S3-compatible bucket credentials and an SMTP account, for the upload and email features

The repository ships the Gradle wrapper, so you don't need a local Gradle install.

### Run locally

```bash
git clone https://github.com/c1n0ptik-dev/tutorly-backend.git
cd tutorly-backend
```

Create `src/main/resources/application.properties` (see [Configuration](#configuration)). Then:

```bash
./gradlew bootRun
```

The API starts on `http://localhost:8080`. Opening that URL in a browser takes you to Swagger UI.

To run against the in-memory H2 database instead:

```bash
SPRING_PROFILES_ACTIVE=staging ./gradlew bootRun
```

## Configuration

Property files are kept out of version control on purpose (see `.gitignore`), so every environment brings its own. The application expects these profiles:

| File | Used for |
| --- | --- |
| `application.properties` | Shared defaults |
| `application-dev.properties` | Local development |
| `application-test.properties` | Automated tests (`SPRING_PROFILES_ACTIVE=test`) |
| `application-staging.properties` | CI smoke run on H2 |
| `application-prod.properties` | Production |

A minimal `application.properties`, with placeholder values:

```properties
# Database
spring.datasource.url=jdbc:sqlserver://<host>:1433;databaseName=<db>;encrypt=true;trustServerCertificate=true
spring.datasource.username=<user>
spring.datasource.password=<password>
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.SQLServerDialect

# JWT: base64-encoded key of at least 256 bits, expiration in milliseconds
token.secret.key=<base64-secret>
token.expiration=86400000

# Object storage (IDrive e2 / any S3-compatible provider)
cloud.aws.endpoint=https://<region>.idrivee2.com
cloud.aws.bucket=<bucket>
cloud.aws.credentials.access-key=<access-key>
cloud.aws.credentials.secret-access-key=<secret-key>

# Mail
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=<sender-address>
spring.mail.password=<app-password>
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true

# Multipart limits (certificates are capped at 5 MB in code)
spring.servlet.multipart.max-file-size=5MB
```

Any of these can also be supplied as environment variables, using Spring's relaxed binding (`SPRING_DATASOURCE_URL`, `TOKEN_SECRET_KEY`, and so on). That is the recommended approach for containers.

To generate a JWT secret:

```bash
openssl rand -base64 32
```

## API

The full, always-current reference is in Swagger UI at `/swagger-ui/index.html`, and the raw spec is at `/v3/api-docs`.

| Method | Path | Auth | Description |
| --- | --- | --- | --- |
| `POST` | `/auth/tutor/signup` | Public | Register a tutor with a certificate (multipart) |
| `POST` | `/auth/signin` | Public | Exchange credentials for a JWT |
| `GET` | `/admin/statistic` | Public* | Tutor counts by status |

\* Admin routes are currently open. See the [roadmap](#roadmap).

Every other route requires an `Authorization: Bearer <token>` header.

### Tutor sign-up

`multipart/form-data` with two parts:

- `request`: JSON with the profile
- `file`: the certificate, PDF only, smaller than 5 MB

```bash
curl -X POST http://localhost:8080/auth/tutor/signup \
  -F 'request={"fullName":"Jane Doe","email":"jane@example.com","password":"Str0ng!Pass","level":"C2"};type=application/json' \
  -F 'file=@certificate.pdf;type=application/pdf'
```

Passwords need at least 8 characters, with an uppercase letter, a lowercase letter, a digit and one of `#?!@$%^&*-`.

### Sign-in

```bash
curl -X POST http://localhost:8080/auth/signin \
  -H 'Content-Type: application/json' \
  -d '{"email":"jane@example.com","password":"Str0ng!Pass"}'
```

```json
{ "token": "eyJhbGciOiJIUzI1NiJ9..." }
```

### Admin statistics

```json
{ "totalTutors": 42, "pendingTutors": 7, "verifiedTutors": 35 }
```

### Errors

Errors share one shape:

```json
{
  "date": "2025-01-15T10:24:03.512",
  "details": "User with jane@example.com already exists.",
  "additional": "User with this email already exists."
}
```

| Exception | Status |
| --- | --- |
| `InvalidFileException` | `400 Bad Request` |
| `UserNotFoundException` | `404 Not Found` |
| `UserAlreadyExistsException` | `409 Conflict` |
| `ImageStorageException`, `EmailSendingException`, anything unhandled | `500 Internal Server Error` |

## Testing

```bash
./gradlew test
```

The suite covers the auth flow end to end with MockMvc (`AuthControllerTests`), plus unit tests for `AuthService`. Object storage and email are mocked, so tests need neither network nor credentials. They do need an `application-test.properties`, typically pointing at H2.

Coverage report:

```bash
./gradlew test jacocoTestReport
```

The HTML report is written to `build/reports/jacoco/test/html/index.html`.

## Docker

The `Dockerfile` is a two-stage build. A Gradle/JDK 17 image compiles the jar, and a slim JDK 17 image runs it on port 8080.

```bash
docker build -t tutorly-backend .
```

```bash
docker run -p 8080:8080 --env-file .env tutorly-backend
```

`docker-compose.backend.yml` runs the API against an external SQL Server:

```bash
docker compose -f docker-compose.backend.yml up --build
```

Keep credentials in an `.env` file or your secret store rather than in the compose file.

## CI/CD and code quality

The GitLab pipeline (`.gitlab-ci.yml`) has four stages:

1. **build**: `./gradlew assemble`
2. **test**: runs the suite with the `test` profile, publishes JUnit results, and keeps the JaCoCo XML report as an artifact
3. **stage**: boots the app with the H2 `staging` profile as a smoke test that it actually starts
4. **build-sonar**: SonarQube analysis that waits on the quality gate. It runs on `main` and on merge requests.

A local SonarQube server with PostgreSQL is available through `docker-compose.sonarqube.yml`:

```bash
docker compose -f docker-compose.sonarqube.yml up -d
```

It then listens on `http://localhost:9000`. Supply the Sonar token through the `SONAR_TOKEN` environment variable or `-Dsonar.token=...` instead of committing it.

## Project structure

```
src/main/java/com/example/Tutorly
├── configuration/   Security, CORS, Swagger, S3 client, password encoder
├── controller/      REST endpoints (auth, admin)
├── dto/             Request and response payloads
├── enums/           Admin levels, tutor and student statuses
├── exception/       Custom exceptions and the global handler
├── filter/          JWT authentication filter
├── mapper/          DTO ⇄ domain mapping (MapStruct)
├── model/           Domain model: User, Tutor, Student, Admin
├── repository/      Repository interfaces, implementations, JPA entities, entity mappers
└── service/         Business logic: auth, JWT, email, storage, file validation, admin
src/main/resources/templates
└── pending-verification-email.html
```

## Roadmap

- Restrict `/admin/**` to admin authorities (method security is already enabled)
- Student registration and profiles
- Admin endpoints to verify or ban tutors
- Tutor search, booking and lesson scheduling
- Refresh tokens and email verification
- Move the CORS origin into configuration instead of code
- Re-enable the Docker build stage in CI
