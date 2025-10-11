# Visual Studio Code Setup Guide

This guide will help you set up and run the Task Manager API in Visual Studio Code.

## 📋 Prerequisites

1. **Visual Studio Code** - [Download here](https://code.visualstudio.com/)
2. **Java 21** - [Download Adoptium/Eclipse Temurin](https://adoptium.net/)
3. **Docker Desktop** - [Download here](https://www.docker.com/products/docker-desktop)

## 🔌 Required VS Code Extensions

Install these extensions from the VS Code marketplace:

### Essential Extensions
1. **Extension Pack for Java** (vscjava.vscode-java-pack)
   - Includes Language Support for Java, Debugger for Java, Maven for Java, Test Runner, and more
   
2. **Spring Boot Extension Pack** (vmware.vscode-boot-dev-pack)
   - Spring Boot Tools, Spring Initializr, and Spring Boot Dashboard

### Recommended Extensions
3. **REST Client** (humao.rest-client) - For testing API endpoints
4. **Docker** (ms-azuretools.vscode-docker) - For managing Docker containers
5. **GitLens** (eamodio.gitlens) - Enhanced Git capabilities

## 🚀 Quick Start

### Step 1: Open the Project

1. Launch Visual Studio Code
2. Click **File** → **Open Folder**
3. Navigate to the `SDLC_Copilot_Task_Manager` directory
4. Click **Select Folder**

### Step 2: Configure Java

1. Press `Ctrl+Shift+P` (Windows/Linux) or `Cmd+Shift+P` (Mac)
2. Type "Java: Configure Java Runtime"
3. Ensure Java 21 is selected for the project

**Alternative**: Create/edit `.vscode/settings.json`:
```json
{
    "java.configuration.runtimes": [
        {
            "name": "JavaSE-21",
            "path": "/path/to/jdk-21",
            "default": true
        }
    ]
}
```

### Step 3: Start the Database

1. Open the integrated terminal: `Ctrl+` ` (backtick) or View → Terminal
2. Run:
   ```bash
   docker-compose up -d
   ```
3. Verify it's running:
   ```bash
   docker ps
   ```

### Step 4: Run the Application

**Option A: Using Spring Boot Dashboard**
1. Click the Spring Boot Dashboard icon in the sidebar (or press `Ctrl+Shift+P` and search for "Spring Boot Dashboard")
2. Find `tasks` application
3. Click the play icon (▶️) to start

**Option B: Using the Main Class**
1. Navigate to `src/main/java/com/devtiro/tasks/TasksApplication.java`
2. You'll see "Run | Debug" options above the main method
3. Click **Run**

**Option C: Using Terminal**
```bash
./mvnw spring-boot:run
```

### Step 5: Verify It's Running

Open your browser and go to:
```
http://localhost:8080/api/task-lists
```

## 🧪 Running Tests

### Run All Tests
1. Open the Testing view (flask icon in sidebar or `Ctrl+Shift+T`)
2. Click the play icon at the top to run all tests

**Or via terminal:**
```bash
./mvnw test
```

### Run Individual Tests
1. Open a test file (e.g., `TaskServiceTest.java`)
2. Click "Run Test" above each test method
3. View results in the Test Results panel

## 🐛 Debugging

### Debug the Application
1. Open `TasksApplication.java`
2. Click **Debug** (above the main method)
3. Set breakpoints by clicking left of line numbers
4. Use the debug toolbar to step through code

### Debug Tests
1. Open any test file
2. Click **Debug Test** above a test method
3. Application will pause at breakpoints in test or implementation code

## 📝 Useful Keyboard Shortcuts

| Action | Windows/Linux | Mac |
|--------|--------------|-----|
| Command Palette | `Ctrl+Shift+P` | `Cmd+Shift+P` |
| Quick Open File | `Ctrl+P` | `Cmd+P` |
| Go to Symbol | `Ctrl+Shift+O` | `Cmd+Shift+O` |
| Find References | `Shift+F12` | `Shift+F12` |
| Rename Symbol | `F2` | `F2` |
| Format Document | `Shift+Alt+F` | `Shift+Option+F` |
| Toggle Terminal | `Ctrl+` ` | `Ctrl+` ` |
| Run Tests | `Ctrl+; A` | `Cmd+; A` |

## 🔧 Project Settings

Create `.vscode/launch.json` for custom run configurations:

```json
{
    "version": "0.2.0",
    "configurations": [
        {
            "type": "java",
            "name": "TasksApplication",
            "request": "launch",
            "mainClass": "com.devtiro.tasks.TasksApplication",
            "projectName": "tasks",
            "env": {
                "SPRING_PROFILES_ACTIVE": "dev"
            }
        }
    ]
}
```

Create `.vscode/settings.json` for workspace settings:

```json
{
    "java.configuration.updateBuildConfiguration": "automatic",
    "java.compile.nullAnalysis.mode": "automatic",
    "editor.formatOnSave": true,
    "java.saveActions.organizeImports": true,
    "files.exclude": {
        "**/.git": true,
        "**/.DS_Store": true,
        "**/target": true
    }
}
```

## 📡 Testing API Endpoints with REST Client

If you installed the REST Client extension, create a file `api-tests.http`:

```http
### Get all task lists
GET http://localhost:8080/api/task-lists

### Create a task list
POST http://localhost:8080/api/task-lists
Content-Type: application/json

{
    "title": "My Project",
    "description": "Project tasks"
}

### Create a task
POST http://localhost:8080/task-lists/{{taskListId}}/tasks
Content-Type: application/json

{
    "title": "Implement feature",
    "description": "Add authentication",
    "priority": "HIGH",
    "status": "TODO",
    "dueDate": "2025-12-31T23:59:00"
}

### Get a specific task
GET http://localhost:8080/api/tasks/{{taskId}}

### Update a task
PUT http://localhost:8080/api/tasks/{{taskId}}
Content-Type: application/json

{
    "title": "Updated task",
    "description": "Updated description",
    "status": "IN_PROGRESS",
    "priority": "HIGH"
}

### Delete a task
DELETE http://localhost:8080/api/tasks/{{taskId}}
```

Click "Send Request" above each section to test endpoints.

## 🐳 Docker Management

### Using Docker Extension
1. Click Docker icon in sidebar
2. View running containers under "Containers"
3. Right-click containers to:
   - View logs
   - Stop/Start
   - Remove
   - Open in browser

### Using Terminal
```bash
# View running containers
docker ps

# View logs
docker-compose logs -f

# Stop containers
docker-compose down

# Restart with clean database
docker-compose down -v
docker-compose up -d
```

## 🔍 Troubleshooting

### Java Extension Not Working
1. Reload Window: `Ctrl+Shift+P` → "Reload Window"
2. Clean Java workspace: `Ctrl+Shift+P` → "Java: Clean Java Language Server Workspace"
3. Ensure Java 21 is configured

### Application Won't Start
1. Check if port 8080 is in use:
   ```bash
   # Linux/Mac
   lsof -i :8080
   
   # Windows
   netstat -ano | findstr :8080
   ```
2. Verify PostgreSQL is running: `docker ps`
3. Check application logs in the terminal

### Tests Not Showing
1. Reload Test Explorer: Click refresh icon in Testing view
2. Clean and rebuild: `./mvnw clean test`
3. Ensure Java Test Runner extension is installed

### Maven Not Found
The project includes Maven Wrapper (`mvnw`), so Maven installation is not required. Always use:
- `./mvnw` on Linux/Mac
- `mvnw.cmd` on Windows

## 📚 Additional Resources

- [VS Code Java Documentation](https://code.visualstudio.com/docs/java/java-tutorial)
- [Spring Boot in VS Code](https://code.visualstudio.com/docs/java/java-spring-boot)
- [Project README](README.md)
- [API Testing Guide](test_endpoints.md)
- [Due Date Examples](DUE_DATE_EXAMPLES.md)

## 💡 Tips

1. **Use the Command Palette** (`Ctrl+Shift+P`) - It's your best friend in VS Code
2. **Enable Auto Import** - VS Code will automatically import required classes
3. **Use the Spring Boot Dashboard** - Provides quick access to run, debug, and manage your app
4. **Leverage IntelliSense** - Code completion works great with Spring Boot
5. **Format on Save** - Enable in settings for consistent code style

---

**Happy Coding in VS Code! 🚀**
