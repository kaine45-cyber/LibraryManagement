package com.example.library.service.impl;

import com.example.library.model.Category;
import com.example.library.repository.CategoryRepository;
import com.example.library.service.CategoryService;
import com.example.library.utils.ValidateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Category service implementation
 */
@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    @Override
    public Category addCategory(Category category) {
        // Validate: ID không được trùng
        if (category == null || category.getId() == null || ValidateUtil.isEmpty(category.getId())) {
            return null;
        }
        
        if (categoryRepository.existsById(category.getId())) {
            return null; // Mã thể loại đã tồn tại
        }
        
        // Validate: Tên thể loại không được để trống
        if (ValidateUtil.isEmpty(category.getName())) {
            return null; // Tên thể loại không được để trống
        }
        
        return categoryRepository.save(category);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Category findById(String id) {
        return categoryRepository.findById(id).orElse(null);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean existsById(String id) {
        return categoryRepository.existsById(id);
    }
}
