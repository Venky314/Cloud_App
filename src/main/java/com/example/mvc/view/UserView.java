package com.example.mvc.view;

import com.example.mvc.model.User;

import java.util.List;

public class UserView {
    public void displayUser(String title, User user) {
        System.out.println("\n" + title);
        System.out.println("----------------------------------------");
        System.out.println("ID: " + user.getId());
        System.out.println("Name: " + user.getName());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Created: " + user.getCreatedAt());
        System.out.println("Updated: " + user.getUpdatedAt());
        System.out.println("----------------------------------------");
    }

    public void displayUserList(String title, List<User> users) {
        System.out.println("\n" + title);
        System.out.println("========================================");
        if (users.isEmpty()) {
            System.out.println("No users found.");
        } else {
            System.out.printf("%-5s %-20s %-25s %-20s %-20s%n", 
                    "ID", "Name", "Email", "Created", "Updated");
            System.out.println("----------------------------------------");
            for (User user : users) {
                System.out.printf("%-5d %-20s %-25s %-20s %-20s%n",
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getCreatedAt().toLocalDate(),
                        user.getUpdatedAt().toLocalDate());
            }
        }
        System.out.println("========================================");
        System.out.println("Total users: " + users.size());
    }

    public void displayMessage(String message) {
        System.out.println("\n" + message);
    }

    public void displayMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           USER MANAGEMENT SYSTEM");
        System.out.println("=".repeat(50));
        System.out.println("1. Create User");
        System.out.println("2. View User by ID");
        System.out.println("3. View All Users");
        System.out.println("4. Update User");
        System.out.println("5. Delete User");
        System.out.println("6. Get User Count");
        System.out.println("7. Exit");
        System.out.println("=".repeat(50));
        System.out.print("Enter your choice (1-7): ");
    }

    public void displayCreateUserPrompt() {
        System.out.println("\n--- Create New User ---");
        System.out.print("Enter name: ");
    }

    public void displayCreateUserEmailPrompt() {
        System.out.print("Enter email: ");
    }

    public void displayGetUserByIdPrompt() {
        System.out.print("Enter user ID: ");
    }

    public void displayUpdateUserPrompt() {
        System.out.println("\n--- Update User ---");
        System.out.print("Enter user ID to update: ");
    }

    public void displayUpdateUserNamePrompt() {
        System.out.print("Enter new name: ");
    }

    public void displayUpdateUserEmailPrompt() {
        System.out.print("Enter new email: ");
    }

    public void displayDeleteUserPrompt() {
        System.out.print("Enter user ID to delete: ");
    }

    public void displayInvalidChoice() {
        System.out.println("Invalid choice! Please enter a number between 1 and 7.");
    }

    public void displayExitMessage() {
        System.out.println("\nThank you for using the User Management System. Goodbye!");
    }
}
