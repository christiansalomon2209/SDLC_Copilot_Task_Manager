# Task Manager - Implementation Details

## Overview
A full-stack web application for managing tasks with complete CRUD (Create, Read, Update, Delete) functionality.

## Architecture

### Backend (Spring Boot)
- **Framework**: Spring Boot 3.5.6
- **Language**: Java 17
- **Database**: PostgreSQL
- **ORM**: Hibernate/JPA
- **Validation**: Bean Validation (Jakarta)

### Frontend (Vanilla JavaScript)
- **HTML5**: Semantic markup
- **CSS3**: Modern styling with gradients and animations
- **JavaScript**: ES6+ features, Fetch API for REST calls

## Key Features

### 1. Task Management
- Create new tasks with title, description, status, priority, and due date
- View all tasks in a card-based layout
- Edit existing tasks inline
- Delete tasks with confirmation
- Real-time character counting for input fields

### 2. Filtering & Sorting
- Filter by status: All, TODO, IN_PROGRESS, DONE
- Sort by: Created Date, Due Date, Status, Priority

### 3. Form Validation
- Client-side validation for required fields
- Character limits: 100 for title, 500 for description
- Visual feedback with character counters
- Server-side Bean Validation for data integrity

### 4. User Experience
- Success/error messages with auto-dismiss
- Responsive design for mobile devices
- Smooth animations and transitions
- Intuitive color-coded status and priority badges

## API Endpoints

### Tasks
```
GET    /api/tasks           - Get all tasks
GET    /api/tasks/{id}      - Get task by ID
POST   /api/tasks           - Create new task
PUT    /api/tasks/{id}      - Update task
DELETE /api/tasks/{id}      - Delete task
```

### Request/Response Format
```json
{
  "id": "uuid",
  "title": "string (max 100)",
  "description": "string (max 500)",
  "status": "TODO | IN_PROGRESS | DONE",
  "priority": "HIGH | MEDIUM | LOW",
  "dueDate": "ISO-8601 datetime"
}
```

## Database Schema

### Tasks Table
- `id`: UUID PRIMARY KEY
- `title`: VARCHAR(100) NOT NULL
- `description`: VARCHAR(500)
- `status`: VARCHAR(20) NOT NULL
- `priority`: VARCHAR(20) NOT NULL
- `due_date`: TIMESTAMP
- `task_list_id`: UUID (Foreign Key)
- `created`: TIMESTAMP NOT NULL
- `updated`: TIMESTAMP NOT NULL

## Setup & Running

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- Docker (for PostgreSQL)

### Steps

1. **Start Database**
   ```bash
   docker compose up -d
   ```

2. **Run Application**
   ```bash
   ./mvnw spring-boot:run
   ```

3. **Access Application**
   - Frontend: http://localhost:8080
   - API Base URL: http://localhost:8080/api

### Running Tests
```bash
./mvnw test
```

## Code Structure

```
src/
├── main/
│   ├── java/com/devtiro/tasks/
│   │   ├── config/              # Configuration classes
│   │   │   └── WebConfig.java   # CORS configuration
│   │   ├── controllers/         # REST controllers
│   │   │   ├── TaskController.java
│   │   │   └── TasksController.java
│   │   ├── domain/
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   └── entities/        # JPA entities
│   │   ├── mappers/             # Entity-DTO mappers
│   │   ├── repositories/        # JPA repositories
│   │   └── services/            # Business logic
│   └── resources/
│       ├── static/              # Frontend assets
│       │   ├── css/
│       │   │   └── styles.css
│       │   ├── js/
│       │   │   └── app.js
│       │   └── index.html
│       └── application.properties
└── test/                        # Unit and integration tests
```

## Design Decisions

### 1. Vanilla JavaScript
- No framework overhead
- Fast load times
- Simple to understand and maintain
- Demonstrates core JavaScript skills

### 2. RESTful API Design
- Standard HTTP methods
- Clear resource naming
- JSON for data exchange
- Proper status codes

### 3. Responsive Design
- Mobile-first approach
- Flexbox and Grid layouts
- Breakpoints for tablet and desktop

### 4. Error Handling
- Global exception handler on backend
- User-friendly error messages
- Graceful degradation

## Future Enhancements

Potential improvements for the application:
- [ ] User authentication and authorization
- [ ] Task categories/tags
- [ ] Search functionality
- [ ] Task attachments
- [ ] Recurring tasks
- [ ] Email notifications
- [ ] Task dependencies
- [ ] Activity/audit log
- [ ] Dark mode
- [ ] Export tasks (CSV, PDF)

## Testing

### Backend Tests (57 tests)
- Unit tests for services
- Integration tests for controllers
- Repository tests
- Validation tests

### Manual Testing Completed
- ✅ CRUD operations
- ✅ Form validation
- ✅ Filter and sort functionality
- ✅ Error handling
- ✅ Responsive design
- ✅ Cross-browser compatibility

## Performance Considerations

- Efficient database queries with JPA
- Minimal JavaScript bundle size
- CSS animations use GPU acceleration
- Lazy loading where applicable
- Database connection pooling (HikariCP)

## Security

- Input validation on both client and server
- SQL injection prevention (JPA parameterized queries)
- XSS prevention (HTML escaping)
- CORS configuration for API access
- Bean Validation constraints

## Browser Support

- Chrome/Edge (latest)
- Firefox (latest)
- Safari (latest)
- Mobile browsers (iOS Safari, Chrome Mobile)

## License

This project is developed as part of a software development lifecycle demonstration.
