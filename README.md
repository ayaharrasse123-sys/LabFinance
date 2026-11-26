# LabFinance

A full-stack financial management application designed
for scientific research laboratories.

## Overview

LabFinance centralizes research project budgets, financial
transactions and financial performance indicators.

The application was developed as a practical prototype
for research laboratory administrative management.

## Features

- Research project management (CRUD)
- Expense registration and management
- Dynamic financial dashboard
- Budget utilization indicators
- Automatic overspending alerts
- Excel report generation
- Database-backed authentication
- Role-based access control
- Automated unit tests

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend development |
| Jakarta EE 11 | Enterprise application framework |
| Jakarta Persistence | Object-relational mapping |
| Jakarta Security | Authentication and authorization |
| PrimeFaces | Interactive web components |
| PostgreSQL | Relational database |
| Payara 7 | Application server |
| Maven | Build and dependency management |
| Apache POI | Excel report generation |
| JUnit 5 | Automated unit testing |
| HTML / CSS | User interface |

## Architecture

The application follows a layered architecture:

Browser / PrimeFaces
        |
JSF Controllers
        |
Business Services
        |
JPA / EntityManager
        |
JDBC Connection Pool
        |
PostgreSQL

## Database

Three relational tables:

- users
- projects
- expenses

The database schema is available in database/schema.sql.

## Installation

1. Install Java 21, Maven, PostgreSQL and Payara 7.
2. Create a PostgreSQL database named labfinance.
3. Execute database/schema.sql in the new database.
4. Create demo users and configure password hashes.
5. Install the PostgreSQL JDBC driver in Payara.
6. Configure a JDBC connection pool named LabFinancePool.
7. Create the JDBC resource jdbc/LabFinanceDS.
8. Run mvn clean package.
9. Deploy target/labfinance.war to Payara.

Application URL:

http://localhost:8080/labfinance/

## Testing

Run the automated unit tests:

    mvn test

Tests cover budget calculations, utilization, warning
thresholds, overspending and zero-budget edge cases.

## Security

Passwords are hashed using PBKDF2WithHmacSHA256 with
random salts and 600,000 iterations.

Database credentials are managed by Payara rather
than embedded in the application source code.

## Limitations

This application is a local demonstration prototype.
Production deployment requires additional integration
tests, HTTPS and security hardening.
