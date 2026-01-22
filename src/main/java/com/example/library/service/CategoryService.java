package com.example.library.service;

import com.example.library.model.Category;
import java.util.List;

/**
 * Category service interface
 */
public interface CategoryService {
    
    /**
     * Add new category
     * @param category category to add
     * @return Category if successful, null if ID already exists or name is empty
     */
    Category addCategory(Category category);
    
    /**
     * Find category by ID
     * @param id category ID
     * @return category if found, null otherwise
     */
    Category findById(String id);
    
    /**
     * Get all categories
     * @return list of all categories
     */
    List<Category> getAllCategories();
    
    /**
     * Check if category ID exists
     * @param id category ID
     * @return true if exists, false otherwise
     */
    boolean existsById(String id);
}
