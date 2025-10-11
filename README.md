# Task Manager API

A comprehensive RESTful API for managing tasks and task lists, built with Spring Boot 3.5.6 and Java 21.

## 📋 Table of Contents

- [Features](#-features)
- [Prerequisites](#-prerequisites)
- [Getting Started](#-getting-started)
- [IDE Setup](#-ide-setup)
- [API Documentation](#-api-documentation)
- [Development](#-development)
- [Testing](#-testing)
- [Project Structure](#-project-structure)
- [Technologies](#-technologies)
- [Troubleshooting](#-troubleshooting)

## ✨ Features

- **Task List Management**: Create, read, update, and delete task lists
- **Task Management**: Full CRUD operations for individual tasks
- **Task Status Tracking**: TODO, IN_PROGRESS, DONE
- **Priority Levels**: LOW, MEDIUM, HIGH
- **Due Date Support**: Optional due dates for tasks
- **Bean Validation**: Input validation for all API endpoints
- **PostgreSQL Integration**: Production-ready database support
- **H2 Database**: In-memory database for testing

## 📦 Prerequisites

Before you begin, ensure you have the following installed:

- **Java 21** or higher ([Download here](https://adoptium.net/))
- **Maven 3.6+** (included via Maven Wrapper)
- **Docker Desktop** (for PostgreSQL database)
- **Git** (for version control)

### Verify Installation

```bash
java -version   # Should show Java 21 or higher
docker --version
```

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/christiansalomon2209/SDLC_Copilot_Task_Manager.git
cd SDLC_Copilot_Task_Manager
```

### 2. Start the Database

The application uses PostgreSQL in production mode. Start it using Docker Compose:

```bash
docker-compose up -d
```

This will start a PostgreSQL instance on port 5432.

### 3. Run the Application

Using Maven Wrapper (recommended):

```bash
# On Linux/Mac
./mvnw spring-boot:run

# On Windows
mvnw.cmd spring-boot:run
```

The application will start on `http://localhost:8080`

### 4. Verify the Application

Open your browser and navigate to:
```
http://localhost:8080/api/task-lists
```

## 🖥️ IDE Setup

### Visual Studio Code

1. **Install Extensions**:
   - [Extension Pack for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack)
   - [Spring Boot Extension Pack](https://marketplace.visualstudio.com/items?itemName=vmware.vscode-boot-dev-pack)

2. **Open the Project**:
   ```bash
   code .
   ```

3. **Configure Java 21**:
   - Press `Ctrl+Shift+P` (or `Cmd+Shift+P` on Mac)
   - Type "Java: Configure Java Runtime"
   - Select Java 21 for the project

4. **Run the Application**:
   - Open `src/main/java/com/devtiro/tasks/TasksApplication.java`
   - Click "Run" above the main method

### IntelliJ IDEA

1. **Open the Project**:
   - File → Open → Select the project directory
   - IntelliJ will automatically detect it as a Maven project

2. **Configure SDK**:
   - File → Project Structure → Project
   - Set SDK to Java 21
   - Set Language level to 21

3. **Run the Application**:
   - Navigate to `TasksApplication.java`
   - Right-click → Run 'TasksApplication'

### Eclipse

1. **Import the Project**:
   - File → Import → Maven → Existing Maven Projects
   - Select the project directory

2. **Configure Java 21**:
   - Right-click project → Properties → Java Compiler
   - Set Compiler compliance level to 21

3. **Run the Application**:
   - Right-click `TasksApplication.java` → Run As → Java Application

## 📚 API Documentation

### Task List Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/task-lists` | Get all task lists |
| GET | `/api/task-lists/{id}` | Get a specific task list |
| POST | `/api/task-lists` | Create a new task list |
| PUT | `/api/task-lists/{id}` | Update a task list |
| DELETE | `/api/task-lists/{id}` | Delete a task list |

### Task Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/task-lists/{taskListId}/tasks` | Get all tasks in a list |
| POST | `/task-lists/{taskListId}/tasks` | Create a new task |
| GET | `/api/tasks/{id}` | Get a specific task |
| PUT | `/api/tasks/{id}` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |

### Example Requests

#### Create a Task List

```bash
curl -X POST http://localhost:8080/api/task-lists \
  -H "Content-Type: application/json" \
  -d '{
    "title": "My Project Tasks",
    "description": "Tasks for the new project"
  }'
```

#### Create a Task

```bash
curl -X POST http://localhost:8080/task-lists/{taskListId}/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Implement feature",
    "description": "Add new authentication feature",
    "dueDate": "2025-12-31T23:59:00",
    "priority": "HIGH",
    "status": "TODO"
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
    "priority": "HIGH"
  }'
```

For more examples, see [test_endpoints.md](test_endpoints.md) and [DUE_DATE_EXAMPLES.md](DUE_DATE_EXAMPLES.md).

## 💻 Development

### Build the Project

```bash
./mvnw clean install
```

### Run Tests

```bash
# Run all tests
./mvnw test

# Run a specific test class
./mvnw test -Dtest=TaskServiceTest

# Run tests with coverage
./mvnw clean test jacoco:report
```

### Code Style

The project follows standard Java conventions:
- Use meaningful variable names
- Keep methods focused and concise
- Write comprehensive tests for new features

### Database Schema

The application automatically creates the following tables:

- `task_lists`: Stores task list information
- `tasks`: Stores individual tasks with references to task lists

Schema is managed by JPA/Hibernate auto-DDL.

## 🧪 Testing

The project includes comprehensive tests:

- **Unit Tests**: Service layer and mapper tests
- **Integration Tests**: API endpoint tests with in-memory H2 database
- **Total Test Coverage**: 57 tests

### Running Tests by Category

```bash
# Service tests
./mvnw test -Dtest=TaskServiceTest,TaskListServiceTests

# Controller tests
./mvnw test -Dtest=*IntegrationTest

# Domain tests
./mvnw test -Dtest=Task*Test
```

## 📁 Project Structure

```
SDLC_Copilot_Task_Manager/
├── src/
│   ├── main/
│   │   ├── java/com/devtiro/tasks/
│   │   │   ├── controllers/         # REST API controllers
│   │   │   ├── domain/
│   │   │   │   ├── dto/            # Data Transfer Objects
│   │   │   │   └── entities/       # JPA entities
│   │   │   ├── mappers/            # DTO ↔ Entity mappers
│   │   │   ├── repositories/       # Spring Data repositories
│   │   │   ├── services/           # Business logic
│   │   │   └── TasksApplication.java
│   │   └── resources/
│   │       └── application.yml     # Application configuration
│   └── test/
│       └── java/com/devtiro/tasks/ # Test classes
├── docker-compose.yml              # PostgreSQL container setup
├── pom.xml                         # Maven dependencies
└── README.md                       # This file
```

## 🔧 Technologies

- **Spring Boot 3.5.6**: Application framework
- **Spring Data JPA**: Database access and ORM
- **Spring Web**: RESTful API support
- **Spring Validation**: Input validation
- **PostgreSQL**: Production database
- **H2 Database**: Testing database
- **Maven**: Build and dependency management
- **JUnit 5**: Testing framework
- **Mockito**: Mocking framework

## 🐛 Troubleshooting

### Application Won't Start

**Problem**: `java.net.ConnectException: Connection refused`

**Solution**: Ensure PostgreSQL is running:
```bash
docker-compose up -d
docker ps  # Verify container is running
```

### Port Already in Use

**Problem**: `Port 8080 is already in use`

**Solution**: Stop the other application or change the port in `application.yml`:
```yaml
server:
  port: 8081
```

### Java Version Mismatch

**Problem**: `release version 21 not supported`

**Solution**: Ensure Java 21 is installed and set as default:
```bash
java -version  # Should show 21.x.x
```

Set `JAVA_HOME` environment variable:
```bash
# Linux/Mac
export JAVA_HOME=/path/to/java-21

# Windows
set JAVA_HOME=C:\path\to\java-21
```

### Tests Failing

**Problem**: Database connection errors in tests

**Solution**: Tests use H2 in-memory database and don't require Docker. If tests fail:
1. Clean and rebuild: `./mvnw clean install`
2. Check for Java version (must be 21+)
3. Review test logs for specific errors

### Docker Issues

**Problem**: Docker containers won't start

**Solution**:
```bash
# Stop and remove existing containers
docker-compose down

# Remove volumes and restart
docker-compose down -v
docker-compose up -d
```

## 📄 License

This project is part of the DevTiro tutorial series.

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/amazing-feature`
3. Commit your changes: `git commit -m 'Add amazing feature'`
4. Push to the branch: `git push origin feature/amazing-feature`
5. Open a Pull Request

## 📞 Support

For questions or issues:
- Create an issue in the GitHub repository
- Check existing documentation in `test_endpoints.md` and `DUE_DATE_EXAMPLES.md`

---

**Happy Coding! 🚀**
