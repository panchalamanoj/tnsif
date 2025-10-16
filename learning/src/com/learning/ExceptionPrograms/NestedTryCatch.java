package com.learning.ExceptionPrograms;

public class NestedTryCatch {
    public static void main(String[] args) {
        try {
            int arr[] = {5, 10, 15};

            try {
                int result = arr[1] / 0;
                System.out.println("Result: " + result);
            } catch (ArithmeticException e) {
                System.out.println("⚠ Inner Catch: Division by zero not allowed.");
            }

            System.out.println(arr[8]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("⚠ Outer Catch: Invalid array index.");
        }

        System.out.println("✅ Program continues...");
    }
}
