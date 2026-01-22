package com.example.library.service;

import com.example.library.model.Book;
import com.example.library.model.Category;
import com.example.library.repository.BookRepository;
import com.example.library.repository.CategoryRepository;
import com.example.library.service.impl.BookServiceImpl;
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
class BookServiceTest {
    
    @Mock
    private BookRepository bookRepository;
    
    @Mock
    private CategoryRepository categoryRepository;
    
    @InjectMocks
    private BookServiceImpl bookService;
    
    private Book book;
    private Category category;
    
    @BeforeEach
    void setUp() {
        category = new Category("CAT001", "Văn học");
        book = new Book("BOOK001", "Đắc Nhân Tâm", "Dale Carnegie", 1936, "Simon & Schuster", category);
    }
    
    @Test
    void testAddBook_Success() {
        // Given
        when(bookRepository.existsById("BOOK001")).thenReturn(false);
        when(categoryRepository.findById("CAT001")).thenReturn(Optional.of(category));
        when(bookRepository.save(any(Book.class))).thenReturn(book);
        
        // When
        Book result = bookService.addBook(book);
        
        // Then
        assertNotNull(result);
        assertEquals("BOOK001", result.getId());
        verify(bookRepository, times(1)).existsById("BOOK001");
        verify(categoryRepository, times(1)).findById("CAT001");
        verify(bookRepository, times(1)).save(any(Book.class));
    }
    
    @Test
    void testAddBook_DuplicateId() {
        // Given
        when(bookRepository.existsById("BOOK001")).thenReturn(true);
        
        // When
        Book result = bookService.addBook(book);
        
        // Then
        assertNull(result);
        verify(bookRepository, times(1)).existsById("BOOK001");
        verify(bookRepository, never()).save(any(Book.class));
    }
    
    @Test
    void testAddBook_EmptyTitle() {
        // Given
        book.setTitle("");
        when(bookRepository.existsById("BOOK001")).thenReturn(false);
        
        // When
        Book result = bookService.addBook(book);
        
        // Then
        assertNull(result);
        verify(bookRepository, times(1)).existsById("BOOK001");
        verify(bookRepository, never()).save(any(Book.class));
    }
    
    @Test
    void testAddBook_InvalidYear() {
        // Given
        book.setPublishYear(3000); // Year in the future
        when(bookRepository.existsById("BOOK001")).thenReturn(false);
        
        // When
        Book result = bookService.addBook(book);
        
        // Then
        assertNull(result);
        verify(bookRepository, times(1)).existsById("BOOK001");
        verify(bookRepository, never()).save(any(Book.class));
    }
    
    @Test
    void testAddBook_CategoryNotFound() {
        // Given
        when(bookRepository.existsById("BOOK001")).thenReturn(false);
        when(categoryRepository.findById("CAT999")).thenReturn(Optional.empty());
        book.getCategory().setId("CAT999");
        
        // When
        Book result = bookService.addBook(book);
        
        // Then
        assertNull(result);
        verify(bookRepository, times(1)).existsById("BOOK001");
        verify(categoryRepository, times(1)).findById("CAT999");
        verify(bookRepository, never()).save(any(Book.class));
    }
    
    @Test
    void testFindById_Success() {
        // Given
        when(bookRepository.findById("BOOK001")).thenReturn(Optional.of(book));
        
        // When
        Book result = bookService.findById("BOOK001");
        
        // Then
        assertNotNull(result);
        assertEquals("BOOK001", result.getId());
        verify(bookRepository, times(1)).findById("BOOK001");
    }
    
    @Test
    void testGetAllBooks() {
        // Given
        List<Book> books = Arrays.asList(book);
        when(bookRepository.findAll()).thenReturn(books);
        
        // When
        List<Book> result = bookService.getAllBooks();
        
        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(bookRepository, times(1)).findAll();
    }
    
    @Test
    void testSearchBooks() {
        // Given
        List<Book> books = Arrays.asList(book);
        when(bookRepository.searchBooks("Đắc")).thenReturn(books);
        
        // When
        List<Book> result = bookService.searchBooks("Đắc");
        
        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(bookRepository, times(1)).searchBooks("Đắc");
    }
    
    @Test
    void testDeleteBook_Success() {
        // Given
        when(bookRepository.existsById("BOOK001")).thenReturn(true);
        doNothing().when(bookRepository).deleteById("BOOK001");
        
        // When
        boolean result = bookService.deleteBook("BOOK001");
        
        // Then
        assertTrue(result);
        verify(bookRepository, times(1)).existsById("BOOK001");
        verify(bookRepository, times(1)).deleteById("BOOK001");
    }
    
    @Test
    void testDeleteBook_NotFound() {
        // Given
        when(bookRepository.existsById("BOOK999")).thenReturn(false);
        
        // When
        boolean result = bookService.deleteBook("BOOK999");
        
        // Then
        assertFalse(result);
        verify(bookRepository, times(1)).existsById("BOOK999");
        verify(bookRepository, never()).deleteById(anyString());
    }
    
    @Test
    void testUpdateBook_Success() {
        // Given
        Book updatedBook = new Book("BOOK001", "Đắc Nhân Tâm (Bản mới)", "Dale Carnegie", 1936, "Simon & Schuster", category);
        when(bookRepository.findById("BOOK001")).thenReturn(Optional.of(book));
        when(categoryRepository.findById("CAT001")).thenReturn(Optional.of(category));
        when(bookRepository.save(any(Book.class))).thenReturn(updatedBook);
        
        // When
        Book result = bookService.updateBook(updatedBook);
        
        // Then
        assertNotNull(result);
        verify(bookRepository, times(1)).findById("BOOK001");
        verify(categoryRepository, times(1)).findById("CAT001");
        verify(bookRepository, times(1)).save(any(Book.class));
    }
    
    @Test
    void testUpdateBook_NotFound() {
        // Given
        Book nonExistentBook = new Book("BOOK999", "Test Book", "Test Author", 2020, "Test Publisher", category);
        when(bookRepository.findById("BOOK999")).thenReturn(Optional.empty());
        
        // When
        Book result = bookService.updateBook(nonExistentBook);
        
        // Then
        assertNull(result);
        verify(bookRepository, times(1)).findById("BOOK999");
        verify(bookRepository, never()).save(any(Book.class));
    }
}

