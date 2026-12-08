# TODO Application

A simple task management web application built with **Java 25**, **Spring Boot**, and **PostgreSQL**. The application allows users to create, view, update, complete, and delete tasks through a clean, server-rendered web interface.

## Overview

TODO Application is a beginner-friendly CRUD project that demonstrates how to build a database-backed web application using the Spring Boot ecosystem.

It follows a layered architecture, separating request handling, business logic, and database operations to keep the application organized and maintainable.

## Features

- **Create Tasks:** Add new tasks to your task list.
- **View Tasks:** Display all saved tasks.
- **Update Tasks:** Modify existing task descriptions.
- **Track Completion:** Mark tasks as completed or incomplete.
- **Delete Tasks:** Remove tasks when they are no longer needed.
- **Database Persistence:** Store task information in PostgreSQL.
- **Server-Side Rendering:** Render the application interface using Thymeleaf.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 25 | Programming language |
| Spring Boot 4.2.0 | Application framework |
| Spring MVC | HTTP request handling |
| Spring Data JPA | Data access and persistence |
| Hibernate | Object-relational mapping |
| PostgreSQL | Relational database |
| Thymeleaf | Server-side HTML rendering |
| Bootstrap 5.3 | UI styling |
| Maven | Build and dependency management |
| Lombok | Boilerplate code reduction |

## Project Structure

```text
TODOApplication/
│
├── src/
│   ├── main/
│   │   ├── java/com/mickey/TODOApplication/
│   │   │   ├── controller/
│   │   │   │   └── TodoController.java
│   │   │   │
│   │   │   ├── entity/
│   │   │   │   └── Todo.java
│   │   │   │
│   │   │   ├── repository/
│   │   │   │   └── TodoRepository.java
│   │   │   │
│   │   │   ├── service/
│   │   │   │   └── TodoService.java
│   │   │   │
│   │   │   └── TodoApplication.java
│   │   │
│   │   └── resources/
│   │       ├── templates/
│   │       │   └── todo.html
│   │       │
│   │       └── application.yaml
│   │
│   └── test/
│
├── .mvn/
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Getting Started

### Prerequisites

Make sure you have the following installed:

- Java 25
- PostgreSQL
- Git

Maven is available through the included Maven Wrapper.

### 1. Clone the Repository

```bash
git clone https://github.com/MickeyBro19/TODOApplication.git

cd TODOApplication
```

### 2. Create the Database

Open PostgreSQL and execute:

```sql
CREATE DATABASE todo;
```

### 3. Configure Environment Variables

Create a `.env` file in the project root directory.

Add your PostgreSQL credentials:

```properties
PG_USER=your_postgres_username
PG_PASS=your_postgres_password
```

The application loads these values through Spring Boot configuration.

**Important:** Do not commit your `.env` file or expose database credentials in your repository.

### 4. Run the Application

**Windows (PowerShell):**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux / macOS:**

```bash
./mvnw spring-boot:run
```

### 5. Access the Application

Once the application starts, open:

```text
http://localhost:8080
```

You can now create and manage your tasks.

## Application Architecture

The application follows a layered architecture.

```text
          Browser
             |
             v
       TodoController
             |
             v
        TodoService
             |
             v
       TodoRepository
             |
             v
        PostgreSQL
```

**Controller Layer**

`TodoController` handles incoming HTTP requests and returns the appropriate Thymeleaf view.

**Service Layer**

`TodoService` contains the application's task management operations, including creating, retrieving, updating, and deleting tasks.

**Repository Layer**

`TodoRepository` extends `JpaRepository` and provides database operations without requiring manually written SQL for basic CRUD functionality.

**Entity Layer**

`Todo` represents the task entity mapped to the PostgreSQL `tasks` table.

## Database Structure

The application uses a `Todo` entity with the following fields:

| Field | Type | Description |
|---|---|---|
| id | Long | Unique task identifier |
| taskContent | String | Task description |
| completionStatus | Boolean | Task completion state |

The task identifier is generated automatically. New tasks have a default completion status of `false`.

## Application Routes

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/` | Retrieve and display all tasks |
| POST | `/addtodo` | Create a new task |
| POST | `/updatetodo/{id}` | Update an existing task |
| POST | `/deletetodo/{id}` | Delete a task |

## Build and Testing

Run the test suite:

**Windows:**

```powershell
.\mvnw.cmd test
```

**Linux / macOS:**

```bash
./mvnw test
```

Build the application:

```bash
./mvnw clean package
```

The generated JAR file will be available inside the `target/` directory.

## Learning Objectives

This project demonstrates practical implementation of:

- Spring Boot application development.
- MVC architecture and request handling.
- Dependency injection.
- Separation of controller, service, and repository layers.
- Spring Data JPA and Hibernate.
- PostgreSQL database integration.
- CRUD operations.
- Thymeleaf server-side rendering.
- Environment-based database configuration.

## Future Improvements

Potential improvements for future iterations:

- Input validation and centralized exception handling.
- REST API endpoints.
- Task filtering and pagination.
- User registration and authentication.
- Docker-based application and database deployment.
- Automated integration testing.

---

**Author:** MickeyBro19

**Repository:** https://github.com/MickeyBro19/TODOApplication

**License:** This project is licensed under the MIT License. You are free to use, modify, and distribute this software, subject to the terms of the MIT License.
