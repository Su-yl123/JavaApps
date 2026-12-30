/*
Student Name: yang xinqi
Student ID: S1580542
BIT235 Assessment 2 Part B
Wiki Content Management and Admin Console
*/
package com.bit235.wikiapp.controller;

import com.bit235.wikiapp.service.ArticleService;
import com.bit235.wikiapp.service.CategoryService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Controller for admin protected dashboard page.
 * Requires valid logged‑in user session.
 */
@Controller
@RequestMapping("/admin")
public class AdminController {
    private final ArticleService articleService;
    private final CategoryService categoryService;

    public AdminController(ArticleService articleService, CategoryService categoryService) {
        this.articleService = articleService;
        this.categoryService = categoryService;
    }

    /**
     * Admin dashboard entry point, check login session before access
     * @param session http user session
     * @param model spring ui model
     * @return admin dashboard template or redirect login
     */
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model){
        if(session.getAttribute("user") == null){
            return "redirect:/";
        }
        model.addAttribute("articles", articleService.getAll());
        model.addAttribute("categories", categoryService.getAll());
        return "admin/dashboard";
    }
}
