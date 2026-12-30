/*
Student Name: yang xinqi
Student ID: S1580542
BIT235 Assessment 2 Part B
Wiki Content Management and Admin Console
*/
package com.bit235.wikiapp.repository;

import com.bit235.wikiapp.model.Article;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * In‑memory repository for article data
 */
@Repository
public class ArticleRepository {
    private final List<Article> articleList = new ArrayList<>();
    private long nextId =1;

    /**
     * Save or update article entity
     * @param article article object
     * @return saved article
     */
    public Article save(Article article){
        if(article.getId() == null){
            article.setId(nextId++);
            articleList.add(article);
        }else{
            articleList.removeIf(a->a.getId().equals(article.getId()));
            articleList.add(article);
        }
        return article;
    }

    /**
     * Find article by id
     * @param id article id
     * @return Optional article
     */
    public Optional<Article> findById(Long id){
        return articleList.stream().filter(a->a.getId().equals(id)).findFirst();
    }

    /**
     * Get all articles
     * @return article list
     */
    public List<Article> findAll(){
        return new ArrayList<>(articleList);
    }

    /**
     * Find articles belonging to given category id
     * @param catId category id
     * @return list of articles
     */
    public List<Article> findByCategoryId(Long catId){
        return articleList.stream().filter(a->a.getCategoryId().equals(catId)).collect(Collectors.toList());
    }

    /**
     * Delete article record
     * @param id article id
     */
    public void deleteById(Long id){
        articleList.removeIf(a->a.getId().equals(id));
    }
}
