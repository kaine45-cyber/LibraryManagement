package com.example.library.utils;

import java.time.Year;

/**
 * Utility class for data validation
 */
public class ValidateUtil {
    
    /**
     * Check if string is empty or null
     * @param str string to check
     * @return true if empty, false otherwise
     */
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
    
    /**
     * Validate publication year
     * Year must be > 0 and <= current year
     * @param year year to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidYear(Integer year) {
        if (year == null) {
            return false;
        }
        int currentYear = Year.now().getValue();
        return year > 0 && year <= currentYear;
    }
    
    /**
     * Get current year
     * @return current year
     */
    public static int getCurrentYear() {
        return Year.now().getValue();
    }
}
