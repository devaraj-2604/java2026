package com.example.service;

import com.example.model.User;

import java.util.HashMap;
import java.util.Map;

public class AuthService {
    private Map<String, String> userDatabase;

    public AuthService() {
        userDatabase = new HashMap<>();
        // Sample users for demonstration purposes
        userDatabase.put("user1", "password1");
        userDatabase.put("user2", "password2");
    }

    public boolean authenticate(String username, String password) {
        return userDatabase.containsKey(username) && userDatabase.get(username).equals(password);
    }

    public User getUser(String username) {
        if (userDatabase.containsKey(username)) {
            return new User(username, userDatabase.get(username));
        }
        return null;
    }
}