# GameStore Management System

A Java-based GameStore Management System built with **Spring Core and Hibernate ORM**. The application provides functionality for managing games, categories, customers, inventory, and customer orders.

The project was developed to practice enterprise Java development concepts, including dependency injection, ORM, transaction management, database relationships, and automated testing.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 17+ | Main programming language |
| Maven | Dependency and build management |
| Spring Core | IoC container and dependency injection |
| Spring AOP | Cross-cutting concerns |
| Spring Transaction Management | Transaction boundaries |
| Hibernate ORM 7 | Object-relational mapping |
| PostgreSQL | Relational database |
| HikariCP | Database connection pooling |
| JUnit 5 | Automated testing |
| Mockito | Mocking and unit testing |

**Note:** This project uses Spring Core, not Spring Boot.

## Features

### Game Management
- Create, update, delete, and retrieve games.
- Organize games into categories.
- Manage game information and prices.

### Category Management
- Create and manage game categories.
- Retrieve categories and their associated games.

### Inventory Management
- Track available game quantities.
- Update inventory when orders are created or modified.
- Restore inventory when order items are removed or orders are cancelled.
- Prevent orders from exceeding available stock.

### Customer Management
- Register and manage customers.
- Retrieve customer information.

### Order Management
- Create orders containing multiple games.
- Add, update, and remove order items.
- Calculate order totals.
- Manage order statuses.
- Handle inventory changes during order operations.

## Architecture

The application follows a layered architecture that separates business logic, persistence, configuration, and cross-cutting concerns.

```text
src/
├── main/
│   ├── java/
│   │   └── com/krmall50/
│   │       ├── config/
│   │       ├── model/
│   │       ├── repository/
│   │       ├── service/
│   │       ├── aspect/
│   │       └── Main.java
│   │
│   └── resources/
│       └── application.properties
│
└── test/
    └── java/
        └── com/krmall50/
            └── ...
```

### Layer Responsibilities

- **Config:** Spring and Hibernate configuration, DataSource setup, and bean definitions.
- **Model:** JPA entities representing database tables.
- **Repository:** Database access and CRUD operations using Hibernate.
- **Service:** Business logic, validation, and transaction management.
- **Aspect:** Cross-cutting functionality implemented using Spring AOP.
- **Test:** Unit and integration tests.

## Database

The application uses PostgreSQL as its relational database and Hibernate for ORM.

Main entities:

- `Game`
- `Category`
- `Inventory`
- `Customer`
- `Order`
- `OrderItem`

Entity relationships are mapped using Jakarta Persistence annotations.

Hibernate handles entity persistence, relationships, and database queries.

## Transaction Management

Spring's declarative transaction management is used to maintain data consistency.

Transactions are managed at the service layer using `@Transactional`.

For example, order operations may involve multiple database changes:

1. Validate the order.
2. Update inventory quantities.
3. Persist order information.
4. Commit the transaction if all operations succeed.

If an unchecked exception occurs, the transaction can be rolled back to prevent partial database updates.

## Aspect-Oriented Programming

Spring AOP is used to implement cross-cutting functionality separately from business logic.

The project includes a performance-monitoring aspect that measures service method execution time.

This demonstrates how aspects can separate concerns such as logging and performance monitoring from the main application logic.

## Getting Started

### Prerequisites

Make sure you have installed:

- JDK 17 or later
- Maven
- PostgreSQL

### 1. Clone the repository

```bash
git clone https://github.com/krmall50/GameStoreManagementSystem.git
cd <project-directory>
```

### 2. Create the database

Create a PostgreSQL database:

```sql
CREATE DATABASE gamestore;
```

### 3. Configure database connection

Create .env with your PostgreSQL credentials.

Example:

```properties
DB_URL = ""
DB_URL_TEST = ""
DB_USERNAME = ""
DB_PASSWORD = ""
```

### 4. Build the project

```bash
mvn clean compile
```

### 5. Run tests

```bash
mvn test
```

### 6. Run the application

Run the application's main entry point through your IDE or Maven configuration.

## Testing

The project uses JUnit 5 and Mockito for automated testing.

Testing covers application services and repository operations, including:

- CRUD operations.
- Business logic validation.
- Inventory management.
- Order operations.
- Transaction rollback behavior.
- Database integration.

Run the complete test suite with:

```bash
mvn test
```

## Learning Objectives

This project demonstrates practical experience with:

- Spring IoC and Dependency Injection.
- Bean configuration and lifecycle.
- Hibernate ORM and entity relationships.
- Repository and Service architectural layers.
- HQL and database operations.
- Declarative transaction management.
- Spring AOP and performance monitoring.
- Database connection pooling with HikariCP.
- Unit and integration testing.
- Transaction rollback and data consistency.

---

**Author:** krmall50
