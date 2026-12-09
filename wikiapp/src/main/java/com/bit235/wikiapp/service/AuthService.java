/*
Student Name: yang xinqi
Student ID: S1580542
BIT235 Assessment 2 Part A
Wiki Administrator Login and User Authentication
*/
package com.bit235.wikiapp.service;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

/**
 * Authentication service for verifying user login credentials
 * Stores user data in in‑memory hash map
 */
@Service
public class AuthService {
    // In‑memory user store (username -> password)
    private final Map<String, String> users = new HashMap<>();

    /**
     * Pre‑load student account only as assessment requirement
     */
    public AuthService() {
        users.put("yangxinqi", "123");
    }

    /**
     * Validate input username and password
     * @param username input user name
     * @param password input password
     * @return true if credentials match stored record
     */
    public boolean authenticate(String username, String password) {
        if (username == null || password == null) return false;
        String stored = users.get(username.trim());
        return stored != null && stored.equals(password);
    }
}
