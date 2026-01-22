package com.example.library.controller;

import com.example.library.model.Book;
import com.example.library.model.Category;
import com.example.library.service.BookService;
import com.example.library.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Controller for Library Management
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class LibraryController {
    
    @Autowired
    private CategoryService categoryService;
    
    @Autowired
    private BookService bookService;
    
    // ========== CATEGORY ENDPOINTS ==========
    
    /**
     * Add new category
     * POST /api/categories
     */
    @PostMapping("/categories")
    public ResponseEntity<?> addCategory(@RequestBody Category category) {
        Category savedCategory = categoryService.addCategory(category);
        if (savedCategory == null) {
            Map<String, String> error = new HashMap<>();
            if (category == null || category.getId() == null) {
                error.put("message", "Category ID is required");
            } else if (categoryService.existsById(category.getId())) {
                error.put("message", "Category ID already exists");
            } else {
                error.put("message", "Category name cannot be empty");
            }
            return ResponseEntity.badRequest().body(error);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCategory);
    }
    
    /**
     * Get all categories
     * GET /api/categories
     */
    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getAllCategories() {
        List<Category> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(categories);
    }
    
    /**
     * Get category by ID
     * GET /api/categories/{id}
     */
    @GetMapping("/categories/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable String id) {
        Category category = categoryService.findById(id);
        if (category == null) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Category not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
        return ResponseEntity.ok(category);
    }
    
    // ========== BOOK ENDPOINTS ==========
    
    /**
     * Add new book
     * POST /api/books
     */
    @PostMapping("/books")
    public ResponseEntity<?> addBook(@RequestBody Book book) {
        Book savedBook = bookService.addBook(book);
        if (savedBook == null) {
            Map<String, String> error = new HashMap<>();
            if (book == null || book.getId() == null) {
                error.put("message", "Book ID is required");
            } else if (bookService.existsById(book.getId())) {
                error.put("message", "Book ID already exists");
            } else if (book.getCategory() == null || book.getCategory().getId() == null) {
                error.put("message", "Category is required");
            } else if (!categoryService.existsById(book.getCategory().getId())) {
                error.put("message", "Category ID does not exist");
            } else {
                error.put("message", "Invalid book data. Please check all required fields and year");
            }
            return ResponseEntity.badRequest().body(error);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBook);
    }
    
    /**
     * Get all books
     * GET /api/books
     */
    @GetMapping("/books")
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> books = bookService.getAllBooks();
        return ResponseEntity.ok(books);
    }
    
    /**
     * Get book by ID
     * GET /api/books/{id}
     */
    @GetMapping("/books/{id}")
    public ResponseEntity<?> getBookById(@PathVariable String id) {
        Book book = bookService.findById(id);
        if (book == null) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Book not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
        return ResponseEntity.ok(book);
    }
    
    /**
     * Search books
     * GET /api/books/search?keyword={keyword}
     */
    @GetMapping("/books/search")
    public ResponseEntity<List<Book>> searchBooks(@RequestParam String keyword) {
        List<Book> books = bookService.searchBooks(keyword);
        return ResponseEntity.ok(books);
    }
    
    /**
     * Delete book by ID
     * DELETE /api/books/{id}
     */
    @DeleteMapping("/books/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable String id) {
        boolean deleted = bookService.deleteBook(id);
        if (!deleted) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Book not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
        Map<String, String> response = new HashMap<>();
        response.put("message", "Book deleted successfully");
        return ResponseEntity.ok(response);
    }
    
    /**
     * Update book
     * PUT /api/books/{id}
     */
    @PutMapping("/books/{id}")
    public ResponseEntity<?> updateBook(@PathVariable String id, @RequestBody Book book) {
        if (book == null || !id.equals(book.getId())) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Book ID mismatch");
            return ResponseEntity.badRequest().body(error);
        }
        
        Book updatedBook = bookService.updateBook(book);
        if (updatedBook == null) {
            Map<String, String> error = new HashMap<>();
            if (!bookService.existsById(id)) {
                error.put("message", "Book not found");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            } else if (book.getCategory() == null || book.getCategory().getId() == null) {
                error.put("message", "Category is required");
            } else if (!categoryService.existsById(book.getCategory().getId())) {
                error.put("message", "Category ID does not exist");
            } else {
                error.put("message", "Invalid book data. Please check all required fields and year");
            }
            return ResponseEntity.badRequest().body(error);
        }
        return ResponseEntity.ok(updatedBook);
    }
}
