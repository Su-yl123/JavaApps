/*
Name: yangxinqi
Student ID: 1580542
BIT235 Assessment 2 Part A
Service Layer: Contains business logic for user login authentication
*/
package com.bit235.wikiapp.service;

import org.springframework.stereotype.Service;

// Mark this class as a Spring Service component for dependency injection
@Service
public class LoginService {
    // Hard‑coded valid administrator username and password as assessment requirement
    private final String validUsername = "yangxinqi";
    private final String validPassword = "123";

    /**
     * Authenticate user input credentials against hard‑coded values
     * @param inputUser username submitted from web form
     * @param inputPwd password submitted from web form
     * @return true if credentials match, false if mismatch
     */
    public boolean authenticate(String inputUser, String inputPwd){
        // Compare user submitted username and password with stored valid credentials
        return validUsername.equals(inputUser) && validPassword.equals(inputPwd);
    }
}
