/*
Name: yangxinqi
Student ID: 1580542
BIT235 Assessment 2 Part A
Controller Layer: Handles HTTP GET / POST web requests, connects view and service
*/
package com.bit235.wikiapp.controller;

import com.bit235.wikiapp.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

// @Controller returns Thymeleaf HTML view pages (not JSON response)
@Controller
public class LoginController {

    // Inject LoginService object managed by Spring framework
    @Autowired
    private LoginService loginService;

    /**
     * Handle GET request to "/login" URL
     * Display the login form webpage to user
     * @return name of thymeleaf template file
     */
    @GetMapping("/login")
    public String showLoginPage(){
        return "login";
    }

    /**
     * Handle POST request when user submits login form
     * Receive form parameters and perform authentication via service layer
     * @param username username input from login form
     * @param password password input from login form
     * @param model Model object passes data from backend to HTML view page
     * @return target template page name (welcome or error)
     */
    @PostMapping("/login")
    public String doLogin(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            Model model
    ){
        // Call service method to check username and password
        boolean loginSuccessful = loginService.authenticate(username, password);

        if(loginSuccessful){
            // Pass username data to welcome view page
            model.addAttribute("name", username);
            return "welcome";
        }else{
            // Pass error message to error view page for invalid login
            model.addAttribute("errorMsg","Invalid username or password! Please try again.");
            return "error";
        }
    }
}
