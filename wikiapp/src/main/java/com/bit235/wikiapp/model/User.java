/*
Student Name: yang xinqi
Student ID: S1580542
BIT235 Assessment 2 Part A
Wiki Administrator Login and User Authentication
*/
package com.bit235.wikiapp.model;

/**
 * User entity to hold user credentials
 */
public class User {
    private String username;
    private String password;

    public User() {}

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
