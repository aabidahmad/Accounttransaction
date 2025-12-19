Wallet Service Application
**Overview**
This project is a Spring Boot application that provides a RESTful API to manage
wallets. It allows performing deposit and withdrawal operations, retrieving 
wallet balances, and handles high concurrency scenarios. 
The application uses PostgreSQL as the database and Liquibase for database migrations. 
The system is containerized using Docker and orchestrated via Docker Compose.


**Features**
REST API Endpoints:
POST /api/v1/wallet: Perform a wallet operation (DEPOSIT or WITHDRAW)
GET /api/v1/wallets/{walletId}: Retrieve wallet balance
High Concurrency Handling: Ensures thread-safe updates for 1000+ RPS per wallet
Validation & Error Handling:
Invalid JSON requests
Wallet not found
Insufficient funds
Database Migrations: Managed via Liquibase
Dockerized Environment: Application and PostgreSQL run in Docker containers
Configuration: Environment-based configuration without rebuilding containers
Automated Tests: Unit and integration tests for endpoints

**Tech Stack**
Java 8–17
Spring Boot 3
PostgreSQL
Liquibase
Docker & Docker Compose
JUnit & Spring Boot Test
**Prerequisites**
Docker and Docker Compose installed
Java 8 or higher (for local tests)
Git

 **Deposit / Withdraw**
**POST /api/v1/wallet**
Content-Type: application/json

{
"walletId": "c1f6b6a2-9d5a-4d31-90c5-7b7a8c2e9f11",
"operationType": "DEPOSIT",
"amount": 1000
}

**Response**
200 OK on success
404 NOT FOUND if wallet does not exist
400 BAD REQUEST for invalid JSON
409 CONFLICT for insufficient funds (on withdraw)

**Get Wallet Balance**

Request
GET /api/v1/wallets/123e4567-e89b-12d3-a456-426614174000
**Response**
{
"walletId": "c1f6b6a2-9d5a-4d31-90c5-7b7a8c2e9f11",
"balance": 2000.00
}
404 NOT FOUND if wallet does not exist


Database Migrations
Managed by Liquibase
Migration scripts are in src/main/resources/db/changelog
Automatically run on container startup

Concurrency Handling
Optimistic or pessimistic locking used to handle high concurrent requests per wallet
Ensures no request is lost or results in 50X errors
