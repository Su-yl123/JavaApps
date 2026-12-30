/*
Student Name: yang xinqi
Student ID: S1580542
BIT235 Assessment 2 Part B
Wiki Content Management and Admin Console
*/
package com.bit235.wikiapp.repository;

import com.bit235.wikiapp.model.Category;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * In‑memory repository for category data
 */
@Repository
public class CategoryRepository {
    private final List<Category> categoryList = new ArrayList<>();
    private long nextId =1;

    /**
     * Save or update category
     * @param cat category object
     * @return saved category
     */
    public Category save(Category cat){
        if(cat.getId() == null){
            cat.setId(nextId++);
            categoryList.add(cat);
        }else{
            categoryList.removeIf(c->c.getId().equals(cat.getId()));
            categoryList.add(cat);
        }
        return cat;
    }

    /**
     * Find category by id
     * @param id category id
     * @return Optional category
     */
    public Optional<Category> findById(Long id){
        return categoryList.stream().filter(c->c.getId().equals(id)).findFirst();
    }

    /**
     * Get all categories
     * @return category list
     */
    public List<Category> findAll(){
        return new ArrayList<>(categoryList);
    }

    /**
     * Delete category by id
     * @param id target category id
     */
    public void deleteById(Long id){
        categoryList.removeIf(c->c.getId().equals(id));
    }
}
