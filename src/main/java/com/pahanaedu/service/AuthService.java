package com.pahanaedu.service;

import com.pahanaedu.model.User;
import java.util.*;
import java.io.*;

public class AuthService {
    private static final String USER_FILE = "users.txt";
    private static AuthService instance;
    private Map<String, User> users;
    
    private AuthService() {
        this.users = new HashMap<>();
        loadUsers();
        initializeDefaultUsers();
    }
    
    public static AuthService getInstance() {
        if (instance == null) {
            instance = new AuthService();
        }
        return instance;
    }
    
    public boolean authenticate(String username, String password) {
        User user = users.get(username);
        return user != null && user.getPassword().equals(password);
    }
    
    public User getUser(String username) {
        return users.get(username);
    }
    
    public boolean addUser(User user) {
        if (users.containsKey(user.getUsername())) {
            return false; // Username already exists
        }
        users.put(user.getUsername(), user);
        saveUsers();
        return true;
    }
    
    private void initializeDefaultUsers() {
        if (users.isEmpty()) {
            // Add default users with different roles
            users.put("admin", new User("admin", "admin123", "ADMIN"));
            users.put("user", new User("user", "user123", "USER"));
            users.put("employee", new User("employee", "emp123", "EMPLOYEE"));
            saveUsers();
        }
    }
    
    private void loadUsers() {
        try (BufferedReader reader = new BufferedReader(new FileReader(USER_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 3) {
                    User user = new User(parts[0], parts[1], parts[2]);
                    users.put(user.getUsername(), user);
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet, start with empty map
        }
    }
    
    private void saveUsers() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(USER_FILE))) {
            for (User user : users.values()) {
                writer.println(String.format("%s|%s|%s",
                    user.getUsername(),
                    user.getPassword(),
                    user.getRole()
                ));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
