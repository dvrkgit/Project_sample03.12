package com.devops.lab;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class StringUtilsTest {
    private StringUtils strings;

    @Before
    public void setUp() { strings = new StringUtils(); }

    @Test public void reverseWord() { assertEquals("olleh", strings.reverse("hello")); }
    @Test public void reverseEmptyString() { assertEquals("", strings.reverse("")); }
    @Test(expected = IllegalArgumentException.class)
    public void reverseNullThrowsException() { strings.reverse(null); }
    @Test public void palindromeIsTrue() { assertTrue(strings.isPalindrome("madam")); }
    @Test public void palindromeIgnoresCaseAndPunctuation() {
        assertTrue(strings.isPalindrome("A man, a plan, a canal: Panama"));
    }
    @Test public void nonPalindromeIsFalse() { assertFalse(strings.isPalindrome("hello")); }
    @Test public void emptyStringIsPalindrome() { assertTrue(strings.isPalindrome("")); }
    @Test(expected = IllegalArgumentException.class)
    public void palindromeNullThrowsException() { strings.isPalindrome(null); }
    @Test public void countVowels() { assertEquals(3, strings.countVowels("education")); }
    @Test public void countVowelsIgnoresCase() { assertEquals(2, strings.countVowels("OpenAI")); }
    @Test public void countVowelsInEmptyString() { assertEquals(0, strings.countVowels("")); }
    @Test(expected = IllegalArgumentException.class)
    public void countVowelsNullThrowsException() { strings.countVowels(null); }
}
