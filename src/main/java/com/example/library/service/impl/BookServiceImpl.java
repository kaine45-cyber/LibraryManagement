package com.example.library.service.impl;

import com.example.library.model.Book;
import com.example.library.model.Category;
import com.example.library.repository.BookRepository;
import com.example.library.repository.CategoryRepository;
import com.example.library.service.BookService;
import com.example.library.utils.ValidateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Book service implementation
 */
@Service
@Transactional
public class BookServiceImpl implements BookService {
    
    @Autowired
    private BookRepository bookRepository;
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    @Override
    public Book addBook(Book book) {
        // Validate: Mã sách không được trùng
        if (book == null || book.getId() == null || ValidateUtil.isEmpty(book.getId())) {
            return null;
        }
        
        if (bookRepository.existsById(book.getId())) {
            return null; // Mã sách đã tồn tại
        }
        
        // Validate: Không được để trống các trường bắt buộc
        if (ValidateUtil.isEmpty(book.getTitle()) ||
            ValidateUtil.isEmpty(book.getAuthor()) ||
            ValidateUtil.isEmpty(book.getPublisher()) ||
            book.getPublishYear() == null) {
            return null; // Các trường bắt buộc không được để trống
        }
        
        // Validate: Năm xuất bản phải là số nguyên, > 0, <= năm hiện tại
        if (!ValidateUtil.isValidYear(book.getPublishYear())) {
            return null; // Năm xuất bản không hợp lệ
        }
        
        // Validate: Kiểm tra mã thể loại phải tồn tại
        if (book.getCategory() == null || book.getCategory().getId() == null) {
            return null; // Thể loại không được để trống
        }
        
        Category category = categoryRepository.findById(book.getCategory().getId()).orElse(null);
        if (category == null) {
            return null; // Mã thể loại không tồn tại
        }
        
        book.setCategory(category);
        return bookRepository.save(book);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Book findById(String id) {
        return bookRepository.findById(id).orElse(null);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Book> searchBooks(String keyword) {
        if (ValidateUtil.isEmpty(keyword)) {
            return getAllBooks();
        }
        return bookRepository.searchBooks(keyword);
    }
    
    @Override
    public boolean deleteBook(String id) {
        if (!bookRepository.existsById(id)) {
            return false;
        }
        bookRepository.deleteById(id);
        return true;
    }
    
    @Override
    public Book updateBook(Book book) {
        if (book == null || book.getId() == null || ValidateUtil.isEmpty(book.getId())) {
            return null;
        }
        
        Book existingBook = bookRepository.findById(book.getId()).orElse(null);
        if (existingBook == null) {
            return null; // Sách không tồn tại
        }
        
        // Validate: Không được để trống các trường bắt buộc
        if (ValidateUtil.isEmpty(book.getTitle()) ||
            ValidateUtil.isEmpty(book.getAuthor()) ||
            ValidateUtil.isEmpty(book.getPublisher()) ||
            book.getPublishYear() == null) {
            return null; // Các trường bắt buộc không được để trống
        }
        
        // Validate: Năm xuất bản phải là số nguyên, > 0, <= năm hiện tại
        if (!ValidateUtil.isValidYear(book.getPublishYear())) {
            return null; // Năm xuất bản không hợp lệ
        }
        
        // Validate: Kiểm tra mã thể loại phải tồn tại
        if (book.getCategory() == null || book.getCategory().getId() == null) {
            return null; // Thể loại không được để trống
        }
        
        Category category = categoryRepository.findById(book.getCategory().getId()).orElse(null);
        if (category == null) {
            return null; // Mã thể loại không tồn tại
        }
        
        // Update book information
        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setPublishYear(book.getPublishYear());
        existingBook.setPublisher(book.getPublisher());
        existingBook.setCategory(category);
        
        return bookRepository.save(existingBook);
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean existsById(String id) {
        return bookRepository.existsById(id);
    }
}
