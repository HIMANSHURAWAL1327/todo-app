# ✅ Java To-Do App

A simple command-line To-Do List application written in Java.

## Features
- Add tasks
- List all tasks with progress tracking
- Mark tasks as complete
- Delete tasks

## Project Structure
```
todo-app/
└── src/
    └── com/
        └── todoapp/
            ├── Main.java                  # Entry point
            ├── model/
            │   └── Todo.java              # Todo data model
            └── service/
                └── TodoService.java       # Business logic
```

## How to Run

### Compile
```bash
cd src
javac -d ../out com/todoapp/model/Todo.java com/todoapp/service/TodoService.java com/todoapp/Main.java
```

### Run
```bash
cd ../out
java com.todoapp.Main
```

## Commands
| Command       | Description              |
|---------------|--------------------------|
| `add <task>`  | Add a new todo           |
| `list`        | Show all todos           |
| `done <id>`   | Mark a todo as complete  |
| `delete <id>` | Remove a todo            |
| `help`        | Show help                |
| `exit`        | Quit the app             |
