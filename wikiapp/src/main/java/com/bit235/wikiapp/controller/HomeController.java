/*
Student Name: yang xinqi
Student ID: S1580542
BIT235 Assessment 2 Part A
Wiki Administrator Login and User Authentication
*/
package com.bit235.wikiapp.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller for protected home page after successful login
 */
@Controller
public class HomeController {

    /**
     * Show home page, check session before access
     * @param session http session holding login user info
     * @param model template data model
     * @return home view or redirect to login if not authenticated
     */
    @GetMapping("/home")
    public String home(HttpSession session, Model model){
        Object user = session.getAttribute("user");
        if(user == null){
            return "redirect:/";
        }
        model.addAttribute("username",user.toString());
        return "home";
    }
}
