/*
Name: yangxinqi
Student ID: 1580542
BIT235 Assessment 2 Part A
Main Spring Boot application startup class
*/
package com.bit235.wikiapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Annotation to mark this class as Spring Boot main application
@SpringBootApplication
public class WikiappApplication {
    public static void main(String[] args) {
        // Launch and run the Spring Boot web application
        SpringApplication.run(WikiappApplication.class, args);
    }
}
