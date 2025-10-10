# Task Due Date API Usage Examples

This document demonstrates how to use the due date functionality in the Tasks API.

## Creating a Task with Due Date

### POST /task-lists/{taskListId}/tasks

**Request Body (with due date):**
```json
{
  "title": "Submit quarterly report",
  "description": "Compile and submit Q4 financial report",
  "dueDate": "2025-12-31T23:59:00",
  "priority": "HIGH",
  "status": "TODO"
}
```

**Request Body (without due date):**
```json
{
  "title": "General office cleanup",
  "description": "Clean and organize the office space",
  "priority": "LOW",
  "status": "TODO"
}
```

**Response (with due date):**
```json
{
  "id": "123e4567-e89b-12d3-a456-426614174000",
  "title": "Submit quarterly report",
  "description": "Compile and submit Q4 financial report",
  "dueDate": "2025-12-31T23:59:00",
  "priority": "HIGH",
  "status": "TODO"
}
```

**Response (without due date):**
```json
{
  "id": "123e4567-e89b-12d3-a456-426614174001",
  "title": "General office cleanup",
  "description": "Clean and organize the office space",
  "dueDate": null,
  "priority": "LOW",
  "status": "TODO"
}
```

## Due Date Format

The due date field uses ISO 8601 LocalDateTime format: `YYYY-MM-DDTHH:mm:ss`

Examples:
- `"2025-12-25T10:30:00"` - Christmas Day at 10:30 AM
- `"2025-01-01T00:00:00"` - New Year's Day at midnight
- `"2025-06-15T14:30:00"` - June 15th at 2:30 PM

## Task Status Options

- `TODO` - Task not yet started (default for new tasks)
- `IN_PROGRESS` - Task currently being worked on
- `DONE` - Task completed (used for progress calculation)

## Task Priority Options

- `LOW` - Low priority task
- `MEDIUM` - Medium priority task (default for new tasks)
- `HIGH` - High priority task

## Sample cURL Commands

### Create a task with due date:
```bash
curl -X POST http://localhost:8080/task-lists/{taskListId}/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Project deadline",
    "description": "Complete the final project deliverable",
    "dueDate": "2025-11-30T17:00:00",
    "priority": "HIGH",
    "status": "TODO"
  }'
```

### Create a task without due date:
```bash
curl -X POST http://localhost:8080/task-lists/{taskListId}/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Code review",
    "description": "Review pull requests when available",
    "priority": "MEDIUM",
    "status": "TODO"
  }'
```

## Database Schema

The `due_date` column in the `tasks` table is nullable, allowing tasks to exist with or without due dates:

```sql
CREATE TABLE tasks (
    id UUID PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    due_date TIMESTAMP,  -- Optional due date
    status VARCHAR(50) NOT NULL,
    priority VARCHAR(50) NOT NULL,
    task_list_id UUID REFERENCES task_lists(id),
    created TIMESTAMP NOT NULL,
    updated TIMESTAMP NOT NULL
);
```