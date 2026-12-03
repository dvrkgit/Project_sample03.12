package com.devops.lab;

/** String helper methods used to demonstrate unit testing and coverage. */
public class StringUtils {
    public String reverse(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Input must not be null");
        }
        return new StringBuilder(value).reverse().toString();
    }

    public boolean isPalindrome(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Input must not be null");
        }
        String normalized = value.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        return normalized.contentEquals(new StringBuilder(normalized).reverse());
    }

    public int countVowels(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Input must not be null");
        }
        int count = 0;
        for (char character : value.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(character) >= 0) {
                count++;
            }
        }
        return count;
    }
}
