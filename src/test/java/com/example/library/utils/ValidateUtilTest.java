package com.example.library.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidateUtilTest {
    
    @Test
    void testIsEmpty_WithNull() {
        assertTrue(ValidateUtil.isEmpty(null));
    }
    
    @Test
    void testIsEmpty_WithEmptyString() {
        assertTrue(ValidateUtil.isEmpty(""));
    }
    
    @Test
    void testIsEmpty_WithWhitespace() {
        assertTrue(ValidateUtil.isEmpty("   "));
    }
    
    @Test
    void testIsEmpty_WithValidString() {
        assertFalse(ValidateUtil.isEmpty("Hello"));
    }
    
    @Test
    void testIsValidYear_WithValidYear() {
        int currentYear = ValidateUtil.getCurrentYear();
        assertTrue(ValidateUtil.isValidYear(2020));
        assertTrue(ValidateUtil.isValidYear(currentYear));
        assertTrue(ValidateUtil.isValidYear(1));
    }
    
    @Test
    void testIsValidYear_WithInvalidYear() {
        assertFalse(ValidateUtil.isValidYear(null));
        assertFalse(ValidateUtil.isValidYear(0));
        assertFalse(ValidateUtil.isValidYear(-1));
        assertFalse(ValidateUtil.isValidYear(ValidateUtil.getCurrentYear() + 1));
    }
    
    @Test
    void testGetCurrentYear() {
        int year = ValidateUtil.getCurrentYear();
        assertTrue(year >= 2024); // Assuming test runs in 2024 or later
    }
}

