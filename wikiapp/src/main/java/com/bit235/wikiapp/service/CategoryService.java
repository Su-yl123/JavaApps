/*
Student Name: yang xinqi
Student ID: S1580542
BIT235 Assessment 2 Part B
Wiki Content Management and Admin Console
*/
package com.bit235.wikiapp.service;

import com.bit235.wikiapp.model.Category;
import com.bit235.wikiapp.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

/**
 * Service for category business operations
 */
@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    /**
     * Get all category records
     * @return list of categories
     */
    public List<Category> getAll(){
        return categoryRepository.findAll();
    }

    /**
     * Find category by id
     * @param id category id
     * @return Optional category
     */
    public Optional<Category> getById(Long id){
        return categoryRepository.findById(id);
    }

    /**
     * Save category entity
     * @param c category instance
     * @return saved category
     */
    public Category save(Category c){
        return categoryRepository.save(c);
    }

    /**
     * Delete category by id
     * @param id category id
     */
    public void delete(Long id){
        categoryRepository.deleteById(id);
    }
}
