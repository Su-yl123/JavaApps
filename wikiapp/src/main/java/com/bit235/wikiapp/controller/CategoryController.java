/*
Student Name: yang xinqi
Student ID: S1580542
BIT235 Assessment 2 Part B
Wiki Content Management and Admin Console
*/
package com.bit235.wikiapp.controller;

import com.bit235.wikiapp.model.Category;
import com.bit235.wikiapp.service.ArticleService;
import com.bit235.wikiapp.service.CategoryService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Controller for category pages and operations
 */
@Controller
@RequestMapping("/categories")
public class CategoryController {
    private final CategoryService categoryService;
    private final ArticleService articleService;

    public CategoryController(CategoryService categoryService, ArticleService articleService) {
        this.categoryService = categoryService;
        this.articleService = articleService;
    }

    /**
     * Show list of all categories
     * @param model spring ui model
     * @return category list template
     */
    @GetMapping
    public String list(Model model){
        List<Category> list = categoryService.getAll();
        model.addAttribute("categories",list);
        return "category/list";
    }

    /**
     * View articles under single selected category
     * @param id category id
     * @param model spring ui model
     * @return category view template
     */
    @GetMapping("/{id}")
    public String view(@PathVariable Long id, Model model){
        var opt = categoryService.getById(id);
        if(opt.isEmpty()) return "redirect:/categories";
        model.addAttribute("category", opt.get());
        // ✅修正方法名称：getByCategory，不是 getByCategoryId
        model.addAttribute("articles", articleService.getByCategory(id));
        return "category/view";
    }

    /**
     * Form route for creating category, redirect to admin dashboard
     * @param session http user session
     * @return redirect path
     */
    @GetMapping("/create")
    public String createForm(HttpSession session){
        if(session.getAttribute("user")==null) return "redirect:/";
        return "redirect:/admin/dashboard";
    }

    /**
     * Handle new category form submit
     * @param name category name input
     * @param session http user session
     * @return redirect admin dashboard
     */
    @PostMapping("/create")
    public String createSubmit(@RequestParam String name, HttpSession session){
        if(session.getAttribute("user")==null) return "redirect:/";
        Category c = new Category();
        c.setName(name);
        categoryService.save(c);
        return "redirect:/admin/dashboard";
    }
}
