package com.apple.game.utils;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class UserDatabase {
    private static final String USER_FILE = "users.txt";
    private Map<String, String> users = new HashMap<>();

    public UserDatabase() {
        loadUsers();
        // Add default user if file is empty
        if (users.isEmpty()) {
            String defaultHashedPassword = PasswordHasher.hashPassword("apple123");
            users.put("John", defaultHashedPassword);
            users.put("Emma", PasswordHasher.hashPassword("mathfun"));
            users.put("Alex", PasswordHasher.hashPassword("apples123"));
            saveUsers();
        }
    }

    private void loadUsers() {
        try (BufferedReader reader = new BufferedReader(new FileReader(USER_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 2) {
                    users.put(parts[0], parts[1]);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("No existing user file. Will create new one.");
        } catch (IOException e) {
            System.out.println("Error loading users: " + e.getMessage());
        }
    }

    private void saveUsers() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USER_FILE))) {
            for (Map.Entry<String, String> entry : users.entrySet()) {
                writer.write(entry.getKey() + ":" + entry.getValue());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving users: " + e.getMessage());
        }
    }

    public boolean checkPassword(String username, String password) {
        String hashedPassword = users.get(username);
        if (hashedPassword != null) {
            return PasswordHasher.checkPassword(password, hashedPassword);
        }
        return false;
    }

    public boolean addUser(String username, String password) {
        if (users.containsKey(username)) {
            return false; // User already exists
        }
        String hashedPassword = PasswordHasher.hashPassword(password);
        users.put(username, hashedPassword);
        saveUsers();
        return true;
    }

    public boolean userExists(String username) {
        return users.containsKey(username);
    }

    public int getUserCount() {
        return users.size();
    }
}