/*
Student Name: yang xinqi
Student ID: S1580542
BIT235 Assessment 2 Part B
Wiki Content Management and Admin Console
*/
package com.bit235.wikiapp.controller;

import com.bit235.wikiapp.model.Article;
import com.bit235.wikiapp.model.Category;
import com.bit235.wikiapp.service.ArticleService;
import com.bit235.wikiapp.service.CategoryService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

/**
 * Controller handles article web requests.
 * Public read access, write operations require logged‑in admin session.
 */
@Controller
@RequestMapping("/articles")
public class ArticleController {
    private final ArticleService articleService;
    private final CategoryService categoryService;

    public ArticleController(ArticleService articleService, CategoryService categoryService) {
        this.articleService = articleService;
        this.categoryService = categoryService;
    }

    /**
     * Display full article list for public viewing
     * @param model spring ui model
     * @return article list template
     */
    @GetMapping
    public String listAll(Model model){
        List<Article> articles = articleService.getAll();
        model.addAttribute("articles", articles);
        return "article/list";
    }

    /**
     * Show single article detail page
     * @param id article primary key
     * @param model spring ui model
     * @return article view template
     */
    @GetMapping("/{id}")
    public String view(@PathVariable Long id, Model model){
        Optional<Article> opt = articleService.getById(id);
        if(opt.isEmpty()) return "redirect:/articles";
        Article art = opt.get();
        Optional<Category> catOpt = categoryService.getById(art.getCategoryId());
        catOpt.ifPresent(cat->model.addAttribute("category",cat));
        model.addAttribute("article",art);
        return "article/view";
    }

    /**
     * Render article creation form for admin
     * @param session http user session
     * @param model spring ui model
     * @return create article template or redirect to login
     */
    @GetMapping("/create")
    public String createForm(HttpSession session, Model model){
        if(session.getAttribute("user") == null) return "redirect:/";
        model.addAttribute("categories", categoryService.getAll());
        return "article/create";
    }

    /**
     * Handle form submit for creating new article
     * @param title article title input
     * @param content article content input
     * @param categoryId selected category id
     * @param session http user session
     * @return redirect to admin dashboard
     */
    @PostMapping("/create")
    public String createSubmit(@RequestParam String title,
                               @RequestParam String content,
                               @RequestParam Long categoryId,
                               HttpSession session){
        if(session.getAttribute("user") == null) return "redirect:/";
        articleService.create(title,content,categoryId);
        return "redirect:/admin/dashboard";
    }

    /**
     * Render article edit form for admin
     * @param id target article id
     * @param session http user session
     * @param model spring ui model
     * @return edit article template
     */
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, HttpSession session, Model model){
        if(session.getAttribute("user") == null) return "redirect:/";
        Optional<Article> opt = articleService.getById(id);
        if(opt.isEmpty()) return "redirect:/admin/dashboard";
        model.addAttribute("article", opt.get());
        model.addAttribute("categories", categoryService.getAll());
        return "article/edit";
    }

    /**
     * Process edit article form submission
     * @param id target article id
     * @param title updated title
     * @param content updated content
     * @param categoryId updated category id
     * @param session http user session
     * @return redirect admin dashboard
     */
    @PostMapping("/edit/{id}")
    public String editSubmit(@PathVariable Long id,
                             @RequestParam String title,
                             @RequestParam String content,
                             @RequestParam Long categoryId,
                             HttpSession session){
        if(session.getAttribute("user") == null) return "redirect:/";
        articleService.update(id,title,content,categoryId);
        return "redirect:/admin/dashboard";
    }

    /**
     * Perform article delete operation for admin
     * @param id article id to delete
     * @param session http user session
     * @return redirect admin dashboard
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, HttpSession session){
        if(session.getAttribute("user") == null) return "redirect:/";
        articleService.delete(id);
        return "redirect:/admin/dashboard";
    }
}
