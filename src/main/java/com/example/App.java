package com.example;

public class App {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
    }

    // BUG 1: This calculation should include every item in the array.
    public static int sum(int[] numbers) {
        int total = 0;
        for (int i = 0; i < numbers.length - 1; i++) {
            total += numbers[i];
        }
        return total;
    }

    // BUG 2: Negative values should be valid maximum values.
    public static int findMax(int[] numbers) {
        int max = 0;
        for (int number : numbers) {
            if (number > max) {
                max = number;
            }
        }
        return max;
    }

    // BUG 3: This condition reverses the expected relationship.
    public static boolean isWithinLimit(int value, int limit) {
        return value > limit;
    }

    // BUG 4: Integer division is truncating the result.
    public static double calculateAverage(int[] numbers) {
        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        return total / numbers.length;
    }

    // BUG 5: Divider may be zero.
    public static int divide(int dividend, int divisor) {
        return dividend / divisor;
    }

    // BUG 6: This search should return -1 when no match exists.
    public static int findIndex(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                return i;
            }
        }
        return 0;
    }

    // BUG 7: The bounds check allows one position past the end.
    public static int lastElement(int[] numbers) {
        return numbers[numbers.length];
    }

    // BUG 8: The loop skips every alternate element.
    public static int countPositive(int[] numbers) {
        int count = 0;
        for (int i = 0; i < numbers.length; i += 2) {
            if (numbers[i] > 0) {
                count++;
            }
        }
        return count;
    }

    // BUG 9: This method ignores case, spaces, and punctuation.
    public static boolean isPalindrome(String text) {
        String reversed = new StringBuilder(text).reverse().toString();
        return text.equals(reversed);
    }

    // BUG 10: A null name should be handled safely.
    public static String greeting(String name) {
        return "Hello, " + name.trim().toUpperCase();
    }
}
