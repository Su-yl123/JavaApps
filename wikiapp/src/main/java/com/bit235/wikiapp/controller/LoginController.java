/*
Student Name: yang xinqi
Student ID: S1580542
BIT235 Assessment 2 Part A
Wiki Administrator Login and User Authentication
*/
package com.bit235.wikiapp.controller;

import com.bit235.wikiapp.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

/**
 * Controller handles login page, login api and logout request
 */
@Controller
public class LoginController {

    private final AuthService authService;

    /**
     * Constructor injection for authentication service
     * @param authService authentication business logic
     */
    public LoginController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * Serve login form page
     * @return login template view name
     */
    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    /**
     * Serve login‑error page for invalid credentials
     * @return login‑error template view name
     */
    @GetMapping("/login-error")
    public String loginErrorPage() {
        return "login-error";
    }

    /**
     * REST API endpoint for ajax login submission
     * @param body request json body contains username and password
     * @param session http session to store logged‑in user
     * @return response entity with login result json
     */
    @PostMapping("/api/login")
    @ResponseBody
    public ResponseEntity<?> login(@RequestBody Map<String,String> body, HttpSession session){
        String username = body.get("username");
        String password = body.get("password");
        if(authService.authenticate(username,password)){
            session.setAttribute("user",username);
            return ResponseEntity.ok(Map.of("success",true,"message","Login successful"));
        }
        return ResponseEntity.status(401).body(Map.of("success",false,"message","Invalid username or password"));
    }

    /**
     * Logout handler, invalidate current user session
     * @param session active http session
     * @return redirect back to login page
     */
    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "redirect:/";
    }
}
