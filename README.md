# Library Management System (Java, SOLID)

## Setup
- Java 17 and Maven installed.
- Build: mvn clean package
- Run: mvn exec:java -Dexec.mainClass="com.example.lms.App"

## Design
- SOLID applied across entities, repositories, and services.
- Strategy for search (title/author/ISBN), Observer for reservations, Factory for repository creation.
- DIP via repository interfaces with in-memory implementations for now.

## Diagram
- See diagram/class-diagram.puml (render and embed in README).

## Demo Scenarios
- Search flows: title, author, ISBN.
- Checkout and return with due dates and inventory updates.
- Reservation queue with notifications on availability.
- Multi-branch transfer with inventory reconciliation.
- Recommendations from borrowing history.

## Logging
- SLF4J + Logback console logs for add/remove, search, checkout/return, reservations, transfers.
