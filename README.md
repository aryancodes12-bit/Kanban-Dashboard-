# Taskly - Minimalist Kanban Board

Taskly is a minimalist Kanban Board productivity web application built with a high-performance Java 21 & Spring Boot 3.x backend and a dynamic, vanilla JavaScript frontend featuring native HTML5 drag-and-drop mechanics.

## Features

- **Dynamic Task Loading**: Pre-populates the board with initial tasks from the project spec.
- **In-Memory Storage**: Uses safe concurrent memory-resident storage (`ConcurrentHashMap`), eliminating database dependencies for fast, lightweight deployment.
- **Interactive UI**: Clean, premium aesthetics with TailwindCSS styling.
- **Task Management**: Create tasks via a modal popup with title validation, description, status, and priority inputs.
- **Native HTML5 Drag & Drop**: Drag cards across columns ("To Do", "In Progress", "Done") to update status, with dynamic styling and item counts.
- **Full Test Coverage**: Spring Boot controller endpoint test suite verifying all REST pathways.

---

## Tech Stack

- **Backend**: Java 21, Spring Boot 3.3.1, Spring MVC, Jakarta Validation, Maven
- **Frontend**: HTML5, Vanilla JavaScript, TailwindCSS, Google Material Icons

---

## API Documentation

The backend exposes the following RESTful endpoints under `/api/tasks`:

| Endpoint | HTTP Method | Request Body | Description |
| --- | --- | --- | --- |
| `/api/tasks` | `GET` | *None* | Fetches all tasks across all columns |
| `/api/tasks` | `POST` | JSON Task object | Creates a new task (validation: Title cannot be empty) |
| `/api/tasks/{id}/status` | `PUT` | Query param: `status` | Moves a task to the specified status |

### Task JSON Schema
```json
{
  "id": "optional-uuid",
  "title": "Design System Audit",
  "description": "Review current UI components against guidelines.",
  "status": "todo",
  "priority": "high"
}
```

---

## Running Locally

### Prerequisites
- Java JDK 21 or higher
- Apache Maven 3.9+ (or use the maven wrapper if configured)

### Clone & Install
```bash
git clone https://github.com/aryancodes12-bit/Kanban-Dashboard-.git
cd Kanban-Dashboard-
```

### Build & Run
Run the Spring Boot application using Maven:
```bash
mvn spring-boot:run
```

Once started, open your browser and navigate to:
```
http://localhost:8080
```

### Running Tests
Execute the unit test suite:
```bash
mvn test
```
