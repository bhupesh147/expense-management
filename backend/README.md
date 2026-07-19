# Expense Management System — Backend

Spring Boot 3.5 backend for the Expense Management System.

## Tech Stack

- Java 17
- Spring Boot 3.5
- Spring Web, Data JPA, Validation, Security
- PostgreSQL
- Spring AI
- Springdoc OpenAPI
- ModelMapper
- Lombok

## Prerequisites

- JDK 17+
- Maven 3.9+
- Docker & Docker Compose (optional)

## Project Structure

```
src/main/java/com/expense/management/
├── ai/
├── config/
├── constant/
├── controller/
├── dto/
│   ├── request/
│   └── response/
├── entity/
├── exception/
├── mapper/
├── repository/
├── security/
├── service/
│   └── impl/
├── specification/
├── util/
└── validation/
```

## Getting Started

### Local Development

1. Start PostgreSQL (via Docker Compose or local instance).
2. Configure environment variables or update `application.yml`.
3. Run the application:

```bash
mvn spring-boot:run
```

### Docker

```bash
docker compose up --build
```

## API Documentation

Once running, access Swagger UI at:

```
http://localhost:8080/api/swagger-ui.html
```

## Environment Variables

| Variable         | Default              | Description              |
|------------------|----------------------|--------------------------|
| `DB_HOST`        | `localhost`          | PostgreSQL host          |
| `DB_PORT`        | `5432`               | PostgreSQL port          |
| `DB_NAME`        | `expense_management` | Database name          |
| `DB_USERNAME`    | `postgres`           | Database username        |
| `DB_PASSWORD`    | `postgres`           | Database password        |
| `SERVER_PORT`    | `8080`               | Application port         |
| `OPENAI_API_KEY` | —                    | Spring AI OpenAI API key |
| `OPENAI_MODEL`   | `gpt-4o-mini`        | OpenAI chat model        |

## Build

```bash
mvn clean package
```
