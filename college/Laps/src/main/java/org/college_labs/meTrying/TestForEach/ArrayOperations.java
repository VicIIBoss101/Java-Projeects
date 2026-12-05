package org.college_labs.meTrying.TestForEach;

public class ArrayOperations {
    private static int[] numbers = {1, 2, 3, 4, 5, 6};

    // Static nested class
    public static class ArrayUtils {
        // Method to calculate the sum of the array
        public static int sum() {
            int total = 0;
            for (int number : numbers) {
                total += number;
            }
            return total;
        }

        // Method to calculate the average of the array
        public static double average() {
            return (double) sum() / numbers.length;
        }
    }
}
