package com.example;

import java.util.Locale;

public class App {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
    }

    public static int sum(int[] numbers) {
        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        return total;
    }

    public static int findMax(int[] numbers) {
        if (numbers.length == 0) {
            throw new IllegalArgumentException("numbers must not be empty");
        }

        int max = numbers[0];
        for (int number : numbers) {
            if (number > max) {
                max = number;
            }
        }
        return max;
    }

    public static boolean isWithinLimit(int value, int limit) {
        return value <= limit;
    }

    public static double calculateAverage(int[] numbers) {
        if (numbers.length == 0) {
            throw new IllegalArgumentException("numbers must not be empty");
        }

        double total = 0;
        for (int number : numbers) {
            total += number;
        }
        return total / numbers.length;
    }

    public static int divide(int dividend, int divisor) {
        if (divisor == 0) {
            throw new ArithmeticException("divisor must not be zero");
        }
        return dividend / divisor;
    }

    public static int findIndex(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static int lastElement(int[] numbers) {
        if (numbers.length == 0) {
            throw new IllegalArgumentException("numbers must not be empty");
        }
        return numbers[numbers.length - 1];
    }

    public static int countPositive(int[] numbers) {
        int count = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > 0) {
                count++;
            }
        }
        return count;
    }

    public static boolean isPalindrome(String text) {
        if (text == null) {
            return false;
        }

        StringBuilder normalized = new StringBuilder();
        text.codePoints()
                .filter(Character::isLetterOrDigit)
                .map(Character::toLowerCase)
                .forEach(normalized::appendCodePoint);
        String value = normalized.toString();
        return value.contentEquals(normalized.reverse());
    }

    public static String greeting(String name) {
        if (name == null || name.isBlank()) {
            return "Hello, guest!";
        }
        return "Hello, " + name.trim().toUpperCase(Locale.ROOT);
    }
}
