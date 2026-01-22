package com.example.library.service;

import com.example.library.model.Book;
import java.util.List;

/**
 * Book service interface
 */
public interface BookService {
    
    /**
     * Add new book
     * @param book book to add
     * @return Book if successful, null if validation fails
     */
    Book addBook(Book book);
    
    /**
     * Find book by ID
     * @param id book ID
     * @return book if found, null otherwise
     */
    Book findById(String id);
    
    /**
     * Get all books
     * @return list of all books
     */
    List<Book> getAllBooks();
    
    /**
     * Search books by keyword (title, author, or category id)
     * @param keyword search keyword
     * @return list of matching books
     */
    List<Book> searchBooks(String keyword);
    
    /**
     * Delete book by ID
     * @param id book ID to delete
     * @return true if successful, false if not found
     */
    boolean deleteBook(String id);
    
    /**
     * Update book information
     * @param book book with updated information
     * @return Book if successful, null if validation fails or not found
     */
    Book updateBook(Book book);
    
    /**
     * Check if book ID exists
     * @param id book ID
     * @return true if exists, false otherwise
     */
    boolean existsById(String id);
}
