package com.example.library.service;

import com.example.library.model.Category;
import com.example.library.repository.CategoryRepository;
import com.example.library.service.impl.CategoryServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {
    
    @Mock
    private CategoryRepository categoryRepository;
    
    @InjectMocks
    private CategoryServiceImpl categoryService;
    
    private Category category;
    
    @BeforeEach
    void setUp() {
        category = new Category("CAT001", "Văn học");
    }
    
    @Test
    void testAddCategory_Success() {
        // Given
        when(categoryRepository.existsById("CAT001")).thenReturn(false);
        when(categoryRepository.save(any(Category.class))).thenReturn(category);
        
        // When
        Category result = categoryService.addCategory(category);
        
        // Then
        assertNotNull(result);
        assertEquals("CAT001", result.getId());
        assertEquals("Văn học", result.getName());
        verify(categoryRepository, times(1)).existsById("CAT001");
        verify(categoryRepository, times(1)).save(category);
    }
    
    @Test
    void testAddCategory_DuplicateId() {
        // Given
        when(categoryRepository.existsById("CAT001")).thenReturn(true);
        
        // When
        Category result = categoryService.addCategory(category);
        
        // Then
        assertNull(result);
        verify(categoryRepository, times(1)).existsById("CAT001");
        verify(categoryRepository, never()).save(any(Category.class));
    }
    
    @Test
    void testAddCategory_EmptyName() {
        // Given
        category.setName("");
        when(categoryRepository.existsById("CAT001")).thenReturn(false);
        
        // When
        Category result = categoryService.addCategory(category);
        
        // Then
        assertNull(result);
        verify(categoryRepository, times(1)).existsById("CAT001");
        verify(categoryRepository, never()).save(any(Category.class));
    }
    
    @Test
    void testFindById_Success() {
        // Given
        when(categoryRepository.findById("CAT001")).thenReturn(Optional.of(category));
        
        // When
        Category result = categoryService.findById("CAT001");
        
        // Then
        assertNotNull(result);
        assertEquals("CAT001", result.getId());
        verify(categoryRepository, times(1)).findById("CAT001");
    }
    
    @Test
    void testFindById_NotFound() {
        // Given
        when(categoryRepository.findById("CAT999")).thenReturn(Optional.empty());
        
        // When
        Category result = categoryService.findById("CAT999");
        
        // Then
        assertNull(result);
        verify(categoryRepository, times(1)).findById("CAT999");
    }
    
    @Test
    void testGetAllCategories() {
        // Given
        List<Category> categories = Arrays.asList(
            new Category("CAT001", "Văn học"),
            new Category("CAT002", "Khoa học")
        );
        when(categoryRepository.findAll()).thenReturn(categories);
        
        // When
        List<Category> result = categoryService.getAllCategories();
        
        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(categoryRepository, times(1)).findAll();
    }
    
    @Test
    void testExistsById() {
        // Given
        when(categoryRepository.existsById("CAT001")).thenReturn(true);
        
        // When
        boolean result = categoryService.existsById("CAT001");
        
        // Then
        assertTrue(result);
        verify(categoryRepository, times(1)).existsById("CAT001");
    }
}

