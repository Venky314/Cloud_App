package com.example.mvc.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

public class UserRepository {
    private static UserRepository instance;
    private final List<User> users;
    private final AtomicInteger idGenerator;

    private UserRepository() {
        this.users = new ArrayList<>();
        this.idGenerator = new AtomicInteger(1);
        initializeSampleData();
    }

    public static UserRepository getInstance() {
        if (instance == null) {
            instance = new UserRepository();
        }
        return instance;
    }

    private void initializeSampleData() {
        create(new User(0, "John Doe", "john.doe@example.com"));
        create(new User(0, "Jane Smith", "jane.smith@example.com"));
        create(new User(0, "Bob Johnson", "bob.johnson@example.com"));
    }

    public User create(User user) {
        user.setId(idGenerator.getAndIncrement());
        users.add(user);
        return user;
    }

    public Optional<User> findById(int id) {
        return users.stream()
                .filter(user -> user.getId() == id)
                .findFirst();
    }

    public List<User> findAll() {
        return new ArrayList<>(users);
    }

    public Optional<User> update(int id, User updatedUser) {
        Optional<User> existingUser = findById(id);
        if (existingUser.isPresent()) {
            User user = existingUser.get();
            user.setName(updatedUser.getName());
            user.setEmail(updatedUser.getEmail());
            user.setUpdatedAt(java.time.LocalDateTime.now());
            return Optional.of(user);
        }
        return Optional.empty();
    }

    public boolean delete(int id) {
        return users.removeIf(user -> user.getId() == id);
    }

    public int count() {
        return users.size();
    }
}
