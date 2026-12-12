# Tasker

A small to-do list web app built with Java, Spring Boot and Thymeleaf. You can add, edit, complete and delete tasks. Tasks are kept in memory, so they are lost when the app restarts.

## Folder structure

```
Tasker/
├── README.md
└── src/
    ├── main/
    │   ├── java/org/example/tasker/
    │   │   ├── TaskerApplication.java
    │   │   ├── TaskController.java
    │   │   ├── TaskService.java
    │   │   └── Task.java
    │   └── resources/templates/
    │       ├── tasks.html
    │       └── tasks_backup.html
    └── test/java/org/example/tasker/
        └── TaskerApplicationTests.java
```

## Files

| File | Purpose |
|---|---|
| `TaskerApplication.java` | Entry point that starts the Spring Boot app |
| `TaskController.java` | Handles the `/tasks` web requests |
| `TaskService.java` | Task logic and in-memory storage |
| `Task.java` | Task model: ID, title, completion status |
| `tasks.html` | Main page, with its styles and script |
| `tasks_backup.html` | Backup of an earlier page, not used by the controller |
| `TaskerApplicationTests.java` | Checks that the application context loads |

## Routes

| Method | Path | Action |
|---|---|---|
| GET | `/tasks` | List tasks |
| POST | `/tasks` | Add a task |
| POST | `/tasks/{id}/edit` | Rename a task |
| POST | `/tasks/{id}/complete` | Set completion status |
| POST | `/tasks/{id}/delete` | Delete a task |
