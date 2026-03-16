package com.example.mvc;

import com.example.mvc.controller.UserController;
import com.example.mvc.view.UserView;

import java.util.Scanner;

public class MainApplication {
    private final UserController userController;
    private final Scanner scanner;
    private boolean running;

    public MainApplication() {
        this.userController = new UserController();
        this.scanner = new Scanner(System.in);
        this.running = true;
    }

    public static void main(String[] args) {
        MainApplication app = new MainApplication();
        app.run();
    }

    public void run() {
        System.out.println("Starting User Management System...");
        
        while (running) {
            userController.displayMenu();
            
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        handleCreateUser();
                        break;
                    case 2:
                        handleGetUserById();
                        break;
                    case 3:
                        handleGetAllUsers();
                        break;
                    case 4:
                        handleUpdateUser();
                        break;
                    case 5:
                        handleDeleteUser();
                        break;
                    case 6:
                        handleGetUserCount();
                        break;
                    case 7:
                        handleExit();
                        break;
                    default:
                        userController.displayMessage("Invalid choice! Please enter a number between 1 and 7.");
                }
            } catch (NumberFormatException e) {
                userController.displayMessage("Invalid input! Please enter a valid number.");
            } catch (Exception e) {
                userController.displayMessage("An error occurred: " + e.getMessage());
            }
            
            if (running) {
                System.out.print("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }

    private void handleCreateUser() {
        UserView view = new UserView();
        view.displayCreateUserPrompt();
        String name = scanner.nextLine().trim();
        
        if (name.isEmpty()) {
            userController.displayMessage("Name cannot be empty!");
            return;
        }
        
        view.displayCreateUserEmailPrompt();
        String email = scanner.nextLine().trim();
        
        if (email.isEmpty()) {
            userController.displayMessage("Email cannot be empty!");
            return;
        }
        
        userController.createUser(name, email);
    }

    private void handleGetUserById() {
        UserView view = new UserView();
        view.displayGetUserByIdPrompt();
        
        try {
            int id = Integer.parseInt(scanner.nextLine());
            userController.getUserById(id);
        } catch (NumberFormatException e) {
            userController.displayMessage("Invalid ID! Please enter a valid number.");
        }
    }

    private void handleGetAllUsers() {
        userController.getAllUsers();
    }

    private void handleUpdateUser() {
        UserView view = new UserView();
        view.displayUpdateUserPrompt();
        
        try {
            int id = Integer.parseInt(scanner.nextLine());
            
            view.displayUpdateUserNamePrompt();
            String name = scanner.nextLine().trim();
            
            if (name.isEmpty()) {
                userController.displayMessage("Name cannot be empty!");
                return;
            }
            
            view.displayUpdateUserEmailPrompt();
            String email = scanner.nextLine().trim();
            
            if (email.isEmpty()) {
                userController.displayMessage("Email cannot be empty!");
                return;
            }
            
            userController.updateUser(id, name, email);
        } catch (NumberFormatException e) {
            userController.displayMessage("Invalid ID! Please enter a valid number.");
        }
    }

    private void handleDeleteUser() {
        UserView view = new UserView();
        view.displayDeleteUserPrompt();
        
        try {
            int id = Integer.parseInt(scanner.nextLine());
            userController.deleteUser(id);
        } catch (NumberFormatException e) {
            userController.displayMessage("Invalid ID! Please enter a valid number.");
        }
    }

    private void handleGetUserCount() {
        userController.getUserCount();
    }

    private void handleExit() {
        UserView view = new UserView();
        view.displayExitMessage();
        running = false;
    }
}
