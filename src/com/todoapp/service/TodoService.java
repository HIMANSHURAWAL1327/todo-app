package com.todoapp.service;

import com.todoapp.model.Todo;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TodoService {
    private List<Todo> todos = new ArrayList<>();

    public Todo addTodo(String title) {
        Todo todo = new Todo(title);
        todos.add(todo);
        System.out.println("Added: " + todo);
        return todo;
    }

    public void listTodos() {
        if (todos.isEmpty()) {
            System.out.println("No todos yet! Add one with: add <task>");
            return;
        }
        System.out.println("\n--- Your To-Do List ---");
        todos.forEach(System.out::println);
        System.out.println("-----------------------");
        long done = todos.stream().filter(Todo::isCompleted).count();
        System.out.printf("Progress: %d/%d completed%n%n", done, todos.size());
    }

    public boolean completeTodo(int id) {
        Optional<Todo> found = todos.stream().filter(t -> t.getId() == id).findFirst();
        if (found.isPresent()) {
            found.get().setCompleted(true);
            System.out.println("Completed: " + found.get());
            return true;
        }
        System.out.println("Todo #" + id + " not found.");
        return false;
    }

    public boolean deleteTodo(int id) {
        boolean removed = todos.removeIf(t -> t.getId() == id);
        if (removed) {
            System.out.println("Deleted todo #" + id);
        } else {
            System.out.println("Todo #" + id + " not found.");
        }
        return removed;
    }
}
