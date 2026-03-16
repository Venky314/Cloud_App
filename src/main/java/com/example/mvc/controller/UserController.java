package com.example.mvc.controller;

import com.example.mvc.model.User;
import com.example.mvc.model.UserRepository;
import com.example.mvc.view.UserView;

import java.util.List;
import java.util.Optional;

public class UserController {
    private final UserRepository userRepository;
    private final UserView userView;

    public UserController() {
        this.userRepository = UserRepository.getInstance();
        this.userView = new UserView();
    }

    public void createUser(String name, String email) {
        User user = new User(0, name, email);
        User createdUser = userRepository.create(user);
        userView.displayUser("User Created:", createdUser);
    }

    public void getUserById(int id) {
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent()) {
            userView.displayUser("User Found:", user.get());
        } else {
            userView.displayMessage("User with ID " + id + " not found.");
        }
    }

    public void getAllUsers() {
        List<User> users = userRepository.findAll();
        userView.displayUserList("All Users:", users);
    }

    public void updateUser(int id, String name, String email) {
        User updatedUser = new User(0, name, email);
        Optional<User> user = userRepository.update(id, updatedUser);
        if (user.isPresent()) {
            userView.displayUser("User Updated:", user.get());
        } else {
            userView.displayMessage("User with ID " + id + " not found for update.");
        }
    }

    public void deleteUser(int id) {
        boolean deleted = userRepository.delete(id);
        if (deleted) {
            userView.displayMessage("User with ID " + id + " deleted successfully.");
        } else {
            userView.displayMessage("User with ID " + id + " not found for deletion.");
        }
    }

    public void getUserCount() {
        int count = userRepository.count();
        userView.displayMessage("Total users: " + count);
    }

    public void displayMenu() {
        userView.displayMenu();
    }

    public void displayMessage(String message) {
        userView.displayMessage(message);
    }
}
