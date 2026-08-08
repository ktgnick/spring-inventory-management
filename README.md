# Inventory Management

A Spring Boot web application for managing a manufacturing inventory of **parts** and **products**. Parts can be sourced in-house or outsourced, products are assembled from associated parts, and the storefront supports purchasing with inventory validation.

## Features

- **Parts** — create, modify, and delete in-house and outsourced parts
- **Products** — create products and associate them with the parts they require
- **Purchasing** — buy products with automatic stock checks and confirmation flow
- **Validation** — custom constraints for min/max inventory, sufficient associated parts, and product pricing
- **Server-rendered UI** — Thymeleaf templates with form handling and error pages
- **Seed data** — bootstrap loader populates sample parts and products on startup

## Tech stack

| Layer | Technology |
|-------|------------|
| Language | Java 17 |
| Framework | Spring Boot 2.6.15 (Web, Data JPA, Validation) |
| View | Thymeleaf |
| Persistence | Spring Data JPA + H2 (in-memory) |
| Build | Maven (wrapper included) |

## Architecture

```
domain/       JPA entities: Part, InhousePart, OutsourcedPart, Product
repositories/ Spring Data JPA repositories
service/      Service interfaces + implementations
validators/   Custom Bean Validation constraints
controllers/  MVC controllers for parts, products, and purchasing
bootstrap/    Startup seed data
resources/    Thymeleaf templates, static CSS, application.properties
```

## Getting started

**Prerequisites:** Java 17 (the Maven wrapper is included — no separate Maven install needed).

```bash
git clone https://github.com/ktgnick/spring-inventory-management.git
cd spring-inventory-management
```

## Running locally

```bash
./mvnw spring-boot:run
```

Then open http://localhost:8080/ for the main screen.

The H2 in-memory database is recreated on each start, so seed data is reloaded every run.

## Testing

```bash
./mvnw test
```

Unit tests cover the domain model, repositories, and service layer.

## Build

```bash
./mvnw clean package
java -jar target/demo-0.0.1-SNAPSHOT.jar
```
