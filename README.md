# 📝 Spring Boot Todo App

A simple, elegant Todo application showcasing modern Spring Boot development patterns with HTMX for dynamic interactions without JavaScript.

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.2-brightgreen)
![Java](https://img.shields.io/badge/Java-21-orange)
![HTMX](https://img.shields.io/badge/HTMX-1.9.10-blue)

## 🎬 Demo

![Todo App Demo](docs/demo.gif)

## ✨ Features

- ➕ **Create** new tasks with title, description, priority, and deadline
- ✅ **Toggle** completion status with visual feedback
- ✏️ **Edit** tasks inline
- 🗑️ **Delete** tasks with hover actions
- 🎯 **Priority levels** (Low, Medium, High) with color-coded badges
- 📅 **Due dates** to track task deadlines
- 🔄 **Real-time updates** without page reload (powered by HTMX)
- 💾 **Persistent storage** with H2 database
- 🎨 **Clean, minimalist light theme** with smooth animations

## 🏗️ Tech Stack

| Technology | Purpose |
|------------|---------|
| **Spring Boot 4.0.2** | Application framework |
| **Spring MVC** | Web layer with Controllers |
| **Spring Data JPA** | Data persistence layer |
| **H2 Database** | In-memory database for development |
| **Liquibase** | Database migrations and versioning |
| **Thymeleaf** | Server-side HTML templating |
| **HTMX** | Dynamic HTML updates without JavaScript |
| **JUnit 5** | Unit testing framework |
| **Mockito** | Mocking framework for tests |
| **Cucumber** | BDD testing framework |

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/example/todo_app/
│   │   ├── TodoAppApplication.java     # Spring Boot entry point
│   │   ├── controller/
│   │   │   └── TodoController.java     # HTTP request handlers
│   │   ├── entity/
│   │   │   └── Todo.java               # JPA entity (database table)
│   │   ├── repository/
│   │   │   └── TodoRepository.java     # Data access layer
│   │   └── service/
│   │       └── TodoService.java        # Business logic layer
│   └── resources/
│       ├── application.yml             # App configuration
│       ├── db/changelog/               # Liquibase migrations
│       ├── static/
│       │   └── styles.css              # CSS styling
│       └── templates/
│           ├── index.html              # Main page
│           └── fragments/              # Thymeleaf fragments for HTMX
└── test/
    ├── java/com/example/todo_app/
    │   ├── CucumberTestRunner.java     # Cucumber test runner
    │   ├── service/
    │   │   └── TodoServiceTest.java    # Unit tests
    │   └── steps/
    │       └── TodoStepDefinitions.java # Cucumber steps
    └── resources/features/
        └── todo.feature                 # BDD scenarios
```

## 🚀 Getting Started

### Prerequisites

- Java 21 or higher
- Maven 3.6+ (or use the included Maven wrapper)

### Running the Application

```bash
# Clone the repository
git clone <repository-url>
cd todo-app

# Run the application
./mvnw spring-boot:run

# Or on Windows
.\mvnw.cmd spring-boot:run
```

The app will be available at: **http://localhost:8080**

### Accessing H2 Console

The H2 database console is available at: **http://localhost:8080/h2-console**

- JDBC URL: `jdbc:h2:mem:todo`
- Username: `sa`
- Password: *(leave empty)*

## 🧪 Running Tests

```bash
# Run all tests
./mvnw test

# Run only unit tests
./mvnw test -Dtest=TodoServiceTest

# Run Cucumber BDD tests
./mvnw test -Dtest=CucumberTestRunner
```

### Test Coverage

| Test Type | Description |
|-----------|-------------|
| **Unit Tests** | Tests `TodoService` with mocked repository |
| **Cucumber Tests** | BDD scenarios testing full application flow |

## 🎨 Screenshots

| Main View | Add Task Modal |
|:---:|:---:|
| ![Main View](docs/screenshots/main-view.png)<br>Clean, minimalist light theme with task list | ![Add Task Modal](docs/screenshots/add-task-modal.png)<br>Modal form to create new tasks |

| Toggle Complete | Edit Mode |
|:---:|:---:|
| ![Toggle Complete](docs/screenshots/toggle-complete.png)<br>Strikethrough effect for completed items | ![Edit Mode](docs/screenshots/edit-mode.png)<br>Inline editing with save/cancel buttons |

## 📝 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/` | Display todo list page |
| POST | `/todos` | Create new todo |
| PUT | `/todos/{id}/toggle` | Toggle completion |
| GET | `/todos/{id}/edit` | Get edit form |
| PUT | `/todos/{id}` | Update todo |
| DELETE | `/todos/{id}` | Delete todo |

---

Made with using Spring Boot, Thymeleaf, and HTMX
