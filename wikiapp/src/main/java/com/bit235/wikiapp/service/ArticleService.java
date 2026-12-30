/*
Student Name: yang xinqi
Student ID: S1580542
BIT235 Assessment 2 Part B
Wiki Content Management and Admin Console
*/
package com.bit235.wikiapp.service;

import com.bit235.wikiapp.model.Article;
import com.bit235.wikiapp.repository.ArticleRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Service implementing article CRUD business logic
 */
@Service
public class ArticleService {
    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    /**
     * Return all stored articles
     * @return article list
     */
    public List<Article> getAll(){
        return articleRepository.findAll();
    }

    /**
     * Lookup article by id
     * @param id article id
     * @return Optional article
     */
    public Optional<Article> getById(Long id){
        return articleRepository.findById(id);
    }

    /**
     * Fetch articles filtered by category id
     * @param catId target category id
     * @return articles list
     */
    public List<Article> getByCategory(Long catId){
        return articleRepository.findByCategoryId(catId);
    }

    /**
     * Create new article with current created date
     * @param title article title
     * @param content article body content
     * @param categoryId linked category id
     * @return persisted article
     */
    public Article create(String title, String content, Long categoryId){
        Article a = new Article();
        a.setTitle(title);
        a.setContent(content);
        a.setCategoryId(categoryId);
        a.setCreatedDate(LocalDate.now());
        return articleRepository.save(a);
    }

    /**
     * Update existing article
     * @param id target article id
     * @param title updated title
     * @param content updated content
     * @param categoryId updated category id
     * @return updated article or null if not found
     */
    public Article update(Long id,String title,String content,Long categoryId){
        Optional<Article> opt = articleRepository.findById(id);
        if(opt.isPresent()){
            Article art = opt.get();
            art.setTitle(title);
            art.setContent(content);
            art.setCategoryId(categoryId);
            return articleRepository.save(art);
        }
        return null;
    }

    /**
     * Delete article record
     * @param id article id
     */
    public void delete(Long id){
        articleRepository.deleteById(id);
    }
}
