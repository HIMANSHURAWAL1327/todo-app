package com.todoapp;

import com.todoapp.service.TodoService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TodoService service = new TodoService();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=============================");
        System.out.println("   Java To-Do App  ");
        System.out.println("=============================");
        printHelp();

        // Add some sample todos to start
        service.addTodo("Learn Java");
        service.addTodo("Build a project");
        service.addTodo("Push to GitHub");
        service.listTodos();

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) continue;

            String[] parts = input.split(" ", 2);
            String command = parts[0].toLowerCase();

            switch (command) {
                case "add":
                    if (parts.length < 2 || parts[1].isBlank()) {
                        System.out.println("Usage: add <task name>");
                    } else {
                        service.addTodo(parts[1]);
                    }
                    break;

                case "list":
                    service.listTodos();
                    break;

                case "done":
                    if (parts.length < 2) {
                        System.out.println("Usage: done <id>");
                    } else {
                        try {
                            service.completeTodo(Integer.parseInt(parts[1]));
                        } catch (NumberFormatException e) {
                            System.out.println("Please provide a valid number.");
                        }
                    }
                    break;

                case "delete":
                    if (parts.length < 2) {
                        System.out.println("Usage: delete <id>");
                    } else {
                        try {
                            service.deleteTodo(Integer.parseInt(parts[1]));
                        } catch (NumberFormatException e) {
                            System.out.println("Please provide a valid number.");
                        }
                    }
                    break;

                case "help":
                    printHelp();
                    break;

                case "quit":
                case "exit":
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Unknown command. Type 'help' for options.");
            }
        }
    }

    private static void printHelp() {
        System.out.println("Commands:");
        System.out.println("  add <task>   - Add a new todo");
        System.out.println("  list         - Show all todos");
        System.out.println("  done <id>    - Mark a todo as complete");
        System.out.println("  delete <id>  - Remove a todo");
        System.out.println("  help         - Show this help");
        System.out.println("  exit         - Quit the app");
        System.out.println();
    }
}
