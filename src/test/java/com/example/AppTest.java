package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AppTest {
    @Test
    void sumIncludesEveryNumber() {
        assertEquals(6, App.sum(new int[]{1, 2, 3}));
        assertEquals(0, App.sum(new int[0]));
    }

    @Test
    void findMaxSupportsAllNegativeNumbersAndRejectsEmptyInput() {
        assertEquals(-2, App.findMax(new int[]{-7, -2, -5}));
        assertThrows(IllegalArgumentException.class, () -> App.findMax(new int[0]));
    }

    @Test
    void isWithinLimitIncludesTheLimit() {
        assertTrue(App.isWithinLimit(5, 5));
        assertTrue(App.isWithinLimit(4, 5));
        assertFalse(App.isWithinLimit(6, 5));
    }

    @Test
    void calculateAveragePreservesFractionalResultsAndRejectsEmptyInput() {
        assertEquals(1.5, App.calculateAverage(new int[]{1, 2}));
        assertThrows(IllegalArgumentException.class, () -> App.calculateAverage(new int[0]));
    }

    @Test
    void divideRejectsZeroDivisor() {
        assertEquals(4, App.divide(12, 3));
        assertThrows(ArithmeticException.class, () -> App.divide(1, 0));
    }

    @Test
    void findIndexReturnsMinusOneWhenTargetIsAbsent() {
        assertEquals(1, App.findIndex(new int[]{4, 7, 9}, 7));
        assertEquals(-1, App.findIndex(new int[]{4, 7, 9}, 3));
    }

    @Test
    void lastElementReturnsFinalValueAndRejectsEmptyInput() {
        assertEquals(9, App.lastElement(new int[]{4, 7, 9}));
        assertThrows(IllegalArgumentException.class, () -> App.lastElement(new int[0]));
    }

    @Test
    void countPositiveChecksEveryElement() {
        assertEquals(2, App.countPositive(new int[]{1, -1, 2, 0}));
    }

    @Test
    void palindromeIgnoresCaseSpacesAndPunctuation() {
        assertTrue(App.isPalindrome("A man, a plan, a canal: Panama!"));
        assertFalse(App.isPalindrome("not a palindrome"));
        assertFalse(App.isPalindrome(null));
    }

    @Test
    void greetingHandlesNullBlankAndWhitespaceNames() {
        assertEquals("Hello, ALICE", App.greeting("  Alice  "));
        assertEquals("Hello, guest!", App.greeting(null));
        assertEquals("Hello, guest!", App.greeting("  "));
    }
}
