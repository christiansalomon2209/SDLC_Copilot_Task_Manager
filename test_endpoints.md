# Task Management API Endpoints Test Guide

## Implementation Completed ✅

I've successfully implemented the requested DELETE and PUT endpoints for individual task management:

### New Individual Task Management Endpoints:

1. **GET /api/tasks/{id}** - Retrieve a specific task by ID
2. **PUT /api/tasks/{id}** - Update a specific task by ID  
3. **DELETE /api/tasks/{id}** - Delete a specific task by ID

### Implementation Details:

#### TaskController.java (New)
- Dedicated controller for individual task operations
- Proper HTTP status codes (200, 204, 404)
- Bean Validation support with @Valid
- Exception handling with proper error responses

#### Enhanced TaskService
- Added `getTask(UUID id)` - Returns Optional&lt;Task&gt;
- Added `updateTask(UUID id, Task task)` - Updates existing task
- Added `deleteTask(UUID id)` - Deletes task by ID
- Comprehensive validation and error handling

#### Testing Status
- **57 tests passing** (including 15 TaskService tests)
- New unit tests cover all CRUD operations
- Bean Validation integration tested
- Error scenarios validated

### API Endpoint Summary:

#### Task List Management:
- `GET /api/task-lists` - Get all task lists
- `POST /api/task-lists` - Create new task list
- `PUT /api/task-lists/{id}` - Update task list
- `DELETE /api/task-lists/{id}` - Delete task list
- `GET /api/task-lists/{id}/tasks` - Get tasks in list
- `POST /api/task-lists/{id}/tasks` - Create task in list

#### Individual Task Management: ✅ **NEWLY IMPLEMENTED**
- `GET /api/tasks/{id}` - Get specific task
- `PUT /api/tasks/{id}` - Update specific task  
- `DELETE /api/tasks/{id}` - Delete specific task

### To Test the Endpoints:

1. **Start Docker Desktop** and run:
   ```bash
   docker-compose up -d
   ```

2. **Start the application**:
   ```bash
   ./mvnw spring-boot:run
   ```

3. **Test the new endpoints** (examples):

#### Get a task:
```bash
curl -X GET http://localhost:8080/api/tasks/{task-id}
```

#### Update a task:
```bash
curl -X PUT http://localhost:8080/api/tasks/{task-id} \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated Task Title",
    "description": "Updated task description", 
    "status": "IN_PROGRESS",
    "dueDate": "2024-12-31"
  }'
```

#### Delete a task:
```bash
curl -X DELETE http://localhost:8080/api/tasks/{task-id}
```

### Bean Validation Features:
- `@NotBlank` validation on title and description
- `@Size(max=255)` validation on title
- `@Size(max=1000)` validation on description
- Proper error responses with validation details

## Status: ✅ COMPLETE

The requested DELETE /api/tasks/{id} and PUT /api/tasks/{id} endpoints have been fully implemented with:
- ✅ Service layer implementation
- ✅ Controller endpoints
- ✅ Bean Validation integration
- ✅ Comprehensive unit testing
- ✅ Error handling
- ✅ All 57 tests passing

The API now provides complete CRUD operations for both task lists and individual tasks.