# Task Manager API

A comprehensive REST API for managing tasks and task lists built with Spring Boot 3.5.6 and Java 21.

## 📋 Table of Contents

- [Features](#features)
- [Technology Stack](#technology-stack)
- [Getting Started](#getting-started)
- [API Documentation](#api-documentation)
- [Database Schema](#database-schema)
- [Testing](#testing)
- [Development](#development)
- [Contributing](#contributing)

## ✨ Features

### Core Functionality
- **Task List Management**: Create, read, update, and delete task lists
- **Task Management**: Full CRUD operations for individual tasks
- **Task-in-List Management**: Manage tasks within specific task lists
- **Due Date Support**: Set and manage task due dates
- **Priority Levels**: Assign priority levels to tasks (LOW, MEDIUM, HIGH)
- **Status Tracking**: Track task status (TODO, IN_PROGRESS, DONE)

### Technical Features
- **Bean Validation**: Input validation using Jakarta Bean Validation
- **RESTful API Design**: Clean, REST-compliant endpoints
- **Database Integration**: PostgreSQL with JPA/Hibernate
- **Error Handling**: Global exception handling with meaningful error messages
- **Comprehensive Testing**: Unit and integration tests with 57 test cases
- **Docker Support**: Containerized PostgreSQL database

## 🛠 Technology Stack

- **Framework**: Spring Boot 3.5.6
- **Language**: Java 21
- **Database**: PostgreSQL (with H2 for testing)
- **ORM**: Spring Data JPA / Hibernate
- **Validation**: Jakarta Bean Validation
- **Testing**: JUnit 5, Mockito, Spring Boot Test
- **Build Tool**: Maven
- **Containerization**: Docker Compose

## 🚀 Getting Started

### Prerequisites

- Java 21 or later
- Docker Desktop
- Maven 3.6+ (or use included Maven wrapper)

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/christiansalomon2209/SDLC_Copilot_Task_Manager.git
   cd SDLC_Copilot_Task_Manager
   ```

2. **Start the PostgreSQL database**
   ```bash
   docker-compose up -d
   ```

3. **Run the application**
   ```bash
   # Using Maven wrapper (recommended)
   ./mvnw spring-boot:run
   
   # Or using Maven directly
   mvn spring-boot:run
   ```

4. **Verify the application is running**
   ```bash
   curl http://localhost:8080/task-lists
   ```

The application will be available at `http://localhost:8080`

### Quick Setup Commands
```bash
# Clone and start everything
git clone https://github.com/christiansalomon2209/SDLC_Copilot_Task_Manager.git
cd SDLC_Copilot_Task_Manager
docker-compose up -d
./mvnw spring-boot:run
```

## 📚 API Documentation

### Task List Management

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| `GET` | `/task-lists` | Get all task lists | - |
| `POST` | `/task-lists` | Create a new task list | `TaskListDto` |
| `GET` | `/task-lists/{id}` | Get a specific task list | - |
| `PUT` | `/task-lists/{id}` | Update a task list | `TaskListDto` |
| `DELETE` | `/task-lists/{id}` | Delete a task list | - |

### Task-in-List Management

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| `GET` | `/task-lists/{listId}/tasks` | Get tasks in a list | - |
| `POST` | `/task-lists/{listId}/tasks` | Create task in a list | `TaskDto` |

### Individual Task Management

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| `GET` | `/api/tasks/{id}` | Get a specific task | - |
| `PUT` | `/api/tasks/{id}` | Update a specific task | `TaskDto` |
| `DELETE` | `/api/tasks/{id}` | Delete a specific task | - |

### Request/Response Examples

#### Create a Task List
```bash
curl -X POST http://localhost:8080/task-lists \
  -H "Content-Type: application/json" \
  -d '{
    "title": "My Task List",
    "description": "A list of important tasks"
  }'
```

#### Create a Task
```bash
curl -X POST http://localhost:8080/task-lists/{listId}/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Complete project",
    "description": "Finish the task manager API",
    "priority": "HIGH",
    "status": "TODO",
    "dueDate": "2025-12-31T23:59:59"
  }'
```

#### Update a Task
```bash
curl -X PUT http://localhost:8080/api/tasks/{taskId} \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated task title",
    "description": "Updated description",
    "status": "IN_PROGRESS",
    "priority": "MEDIUM"
  }'
```

### Data Models

#### TaskListDto
```json
{
  "id": "uuid",
  "title": "string (required, max 100 chars)",
  "description": "string (optional, max 500 chars)",
  "count": "integer",
  "progress": "double",
  "tasks": ["TaskDto array"]
}
```

#### TaskDto
```json
{
  "id": "uuid",
  "title": "string (required, max 100 chars)",
  "description": "string (optional, max 500 chars)",
  "dueDate": "datetime (ISO 8601)",
  "priority": "LOW | MEDIUM | HIGH",
  "status": "TODO | IN_PROGRESS | DONE"
}
```

## 🗃 Database Schema

### Tables

#### task_lists
- `id` (UUID, Primary Key)
- `title` (VARCHAR, NOT NULL)
- `description` (TEXT)
- `created` (TIMESTAMP, NOT NULL)
- `updated` (TIMESTAMP, NOT NULL)

#### tasks
- `id` (UUID, Primary Key)
- `title` (VARCHAR, NOT NULL)
- `description` (TEXT)
- `due_date` (TIMESTAMP)
- `status` (ENUM: TODO, IN_PROGRESS, DONE)
- `priority` (ENUM: LOW, MEDIUM, HIGH)
- `task_list_id` (UUID, Foreign Key)
- `created` (TIMESTAMP, NOT NULL)
- `updated` (TIMESTAMP, NOT NULL)

### Relationships
- One task list can have many tasks (One-to-Many)
- Each task belongs to exactly one task list (Many-to-One)

## 🧪 Testing

### Run All Tests
```bash
./mvnw test
```

### Test Coverage
- **57 total tests** with 100% pass rate
- **Unit Tests**: Service layer logic and validation
- **Integration Tests**: Controller endpoints and data flow
- **Entity Tests**: Domain model validation

### Test Categories
- `TaskServiceTest`: 15 tests covering CRUD operations
- `TaskListServiceTests`: 9 tests for task list management
- `CharacterLimitIntegrationTest`: 6 tests for validation
- `TaskDueDateIntegrationTest`: 2 tests for due date handling
- Plus additional entity and mapper tests

### Run Specific Test Categories
```bash
# Run only unit tests
./mvnw test -Dtest="*Test"

# Run only integration tests
./mvnw test -Dtest="*IntegrationTest"
```

## 🔧 Development

### Project Structure
```
src/
├── main/java/com/devtiro/tasks/
│   ├── controllers/          # REST controllers
│   ├── domain/
│   │   ├── dto/             # Data Transfer Objects
│   │   └── entities/        # JPA entities
│   ├── mappers/             # Entity-DTO mappers
│   ├── repositories/        # Data access layer
│   └── services/            # Business logic layer
├── main/resources/
│   └── application.properties
└── test/java/               # Test classes
```

### Configuration

#### Database Configuration
The application uses different databases for different profiles:
- **Development/Production**: PostgreSQL (via Docker)
- **Testing**: H2 in-memory database

#### Application Properties
Key configuration in `src/main/resources/application.properties`:
```properties
# PostgreSQL Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/postgres
spring.datasource.username=postgres
spring.datasource.password=changemeinprod!

# JPA Configuration
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
```

### Code Quality

#### Validation Rules
- **Task titles**: Required, max 100 characters
- **Task descriptions**: Optional, max 500 characters
- **Task list titles**: Required, max 100 characters
- **Task list descriptions**: Optional, max 500 characters

#### Error Handling
- Global exception handler for consistent error responses
- Meaningful error messages for validation failures
- Proper HTTP status codes (200, 201, 204, 400, 404)

### Building for Production

```bash
# Build JAR file
./mvnw clean package

# Run the built JAR
java -jar target/tasks-0.0.1-SNAPSHOT.jar
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/new-feature`)
3. Commit your changes (`git commit -am 'Add new feature'`)
4. Push to the branch (`git push origin feature/new-feature`)
5. Create a Pull Request

### Development Guidelines
- Follow Spring Boot best practices
- Write tests for new functionality
- Use meaningful commit messages
- Ensure all tests pass before submitting PR

## 📝 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👥 Authors

- **Christian Salomon** - *Initial work* - [christiansalomon2209](https://github.com/christiansalomon2209)

## 🔗 Links

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Jakarta Bean Validation](https://beanvalidation.org/)

---

## 📞 Support

If you have any questions or run into issues, please create an issue in the GitHub repository.
