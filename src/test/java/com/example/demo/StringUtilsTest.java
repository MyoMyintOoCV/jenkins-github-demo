package com.example.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("StringUtils Tests")
class StringUtilsTest {
    
    @Test
    @DisplayName("Test string reversal")
    void testReverse() {
        assertEquals("cba", StringUtils.reverse("abc"));
        assertEquals("", StringUtils.reverse(""));
        assertEquals("a", StringUtils.reverse("a"));
        assertEquals("racecar", StringUtils.reverse("racecar"));
    }
    
    @Test
    @DisplayName("Test reverse with null input")
    void testReverseNull() {
        assertNull(StringUtils.reverse(null));
    }
    
    @ParameterizedTest
    @ValueSource(strings = {"racecar", "A man a plan a canal Panama", "madam", "12321"})
    @DisplayName("Test palindrome detection with valid palindromes")
    void testIsPalindrome_Valid(String input) {
        assertTrue(StringUtils.isPalindrome(input));
    }
    
    @ParameterizedTest
    @ValueSource(strings = {"hello", "world", "not a palindrome"})
    @DisplayName("Test palindrome detection with non-palindromes")
    void testIsPalindrome_Invalid(String input) {
        assertFalse(StringUtils.isPalindrome(input));
    }
    
    @Test
    @DisplayName("Test palindrome with null input")
    void testIsPalindromeNull() {
        assertFalse(StringUtils.isPalindrome(null));
    }
    
    @ParameterizedTest
    @CsvSource({
        "'hello', 2",
        "'WORLD', 1",
        "'aeiou', 5", 
        "'bcdfg', 0",
        "'', 0"
    })
    @DisplayName("Test vowel counting")
    void testCountVowels(String input, int expectedCount) {
        assertEquals(expectedCount, StringUtils.countVowels(input));
    }
    
    @Test
    @DisplayName("Test count vowels with null input")
    void testCountVowelsNull() {
        assertEquals(0, StringUtils.countVowels(null));
    }
    
    @Test
    @DisplayName("Test word capitalization")
    void testCapitalizeWords() {
        assertEquals("Hello World", StringUtils.capitalizeWords("hello world"));
        assertEquals("Java Programming", StringUtils.capitalizeWords("JAVA PROGRAMMING"));
        assertEquals("Test", StringUtils.capitalizeWords("test"));
        assertEquals("Multiple   Spaces", StringUtils.capitalizeWords("multiple   spaces"));
    }
    
    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("Test capitalize words with null and empty input")
    void testCapitalizeWordsNullOrEmpty(String input) {
        assertEquals(input, StringUtils.capitalizeWords(input));
    }
}