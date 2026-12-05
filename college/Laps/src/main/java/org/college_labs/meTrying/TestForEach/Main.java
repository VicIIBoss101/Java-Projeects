package org.college_labs.meTrying.TestForEach;

public  class Main {
    public static void main(String[] args) {
// Using the static nested class to perform operations on the array
        int totalSum = ArrayOperations.ArrayUtils.sum();
        double average = ArrayOperations.ArrayUtils.average();
        System.out.println("Sum of the array: " + totalSum);
        System.out.println("Average of the array: " + average);
    }
}