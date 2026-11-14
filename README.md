# Razorpay Payment Gateway

A Java and Spring Boot backend project for a payment-gateway platform. The codebase establishes merchant, payment, refund, settlement, webhook, and card-vault domain models, with merchant signup as the currently implemented REST API.

> **Project status:** This project is a work in progress and is not ready for production use. In particular, merchant signup currently saves the submitted password without hashing it. Do not use real credentials or expose this service publicly.

This is an independent project and is not affiliated with or endorsed by Razorpay.

## Features

- Merchant signup with request validation and duplicate-email detection.
- PostgreSQL persistence through Spring Data JPA and Hibernate.
- Domain models and status types for payments, orders, refunds, settlements, webhooks, and card-vault records.
- Centralized handling for duplicate-resource and not-found errors.

The domain models are groundwork; they do not imply that payment processing, refunds, settlements, webhook delivery, or card-vault API workflows are implemented.

## Technology

- Java 25
- Spring Boot 4.1.2
- Spring Web MVC
- Spring Data JPA / Hibernate
- PostgreSQL
- Maven Wrapper

## Getting started

### Prerequisites

- JDK 25
- PostgreSQL

Create a PostgreSQL database (the default database name is `razorpayDB`) and provide connection details through environment variables. The application reads:

| Variable | Default | Description |
| --- | --- | --- |
| `DB_URL` | `jdbc:postgresql://localhost:5432/razorpayDB` | JDBC URL for PostgreSQL |
| `DB_USER` | `postgres` | Database username |
| `DB_PASS` | Set this explicitly | Database password |

Set `DB_PASS` to a local development password before starting the application. Do not commit credentials to the repository. Hibernate is configured to update the schema automatically and SQL logging is enabled in the current development configuration.

### Run the application

From the project root, set your database password and start Spring Boot:

**Windows PowerShell**

```powershell
$env:DB_PASS = "your-local-database-password"
.\mvnw.cmd spring-boot:run
```

**macOS / Linux**

```bash
export DB_PASS="your-local-database-password"
./mvnw spring-boot:run
```

The server uses Spring Boot's default port, `8080`. To build the project, run `.\mvnw.cmd clean package` on Windows or `./mvnw clean package` on macOS/Linux.

## API

### Sign up a merchant

`POST /v1/auth/signup`

```http
Content-Type: application/json
```

```json
{
  "name": "Acme Store",
  "email": "owner@example.com",
  "password": "change-me-please",
  "businessName": "Acme Retail",
  "businessType": "PRIVATE_LIMITED"
}
```

Required fields are `name`, `email`, and `password`. The password must contain 8–100 characters; `name` is limited to 50 characters. `businessName` is optional and limited to 50 characters. `businessType` is optional and, when provided, must be one of `LLP`, `PROPRIETORSHIP`, `PARTNERSHIP`, `PRIVATE_LIMITED`, `PUBLIC_LIMITED`, or `TRUST`.

A successful request returns **201 Created**:

```json
{
  "id": "8b0af5fb-06d4-4c8a-8cda-c53e9a23fe42",
  "name": "Acme Store",
  "email": "owner@example.com",
  "businessName": "Acme Retail",
  "businessType": "PRIVATE_LIMITED",
  "merchantStatus": "PENDING_KYC"
}
```

An email already registered for a merchant returns **409 Conflict** with an error response.

## Project layout

```text
src/
├── main/
│   ├── java/com/main/razorpay/
│   │   ├── common/       # Shared entities, enums, and exception handling
│   │   ├── merchant/     # Merchant signup, users, API keys, and webhook config
│   │   ├── operations/   # Settlement, webhook, and dead-letter domain models
│   │   ├── payment/      # Order, payment, transition-log, and refund models
│   │   └── vault/        # Card and token domain models
│   └── resources/
│       └── application.yaml
└── test/
    └── java/             # Spring application context test
```

## Tests

Run the test suite with `.\mvnw.cmd test` on Windows or `./mvnw test` on macOS/Linux. Tests that load the Spring application context require a reachable PostgreSQL database and valid `DB_URL`, `DB_USER`, and `DB_PASS` settings.

## License

No license is currently specified. Unless a license is added, all rights remain with the copyright holder.
