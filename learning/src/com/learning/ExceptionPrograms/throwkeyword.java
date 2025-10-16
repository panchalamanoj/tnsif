package com.learning.ExceptionPrograms;

public class throwkeyword {
    public static void main(String[] args) {
        try {
            // calling method that uses throw
            validateScore(95);
        } catch (ArithmeticException e) {
            System.out.println("⚠ Exception caught: " + e.getMessage());
        }

        try {
            validateScore(150);
        } catch (ArithmeticException e) {
            System.out.println("⚠ Exception caught: " + e.getMessage());
        }
    }

    // Method with throw
    static void validateScore(int score) {
        if (score > 100) {
            // explicitly throwing an exception
            throw new ArithmeticException("Score cannot exceed 100.");
        } else {
            System.out.println("✅ Score is valid: " + score);
        }
    }
}

//output
//✅ Score is valid: 95
//⚠ Exception caught: Score cannot exceed 100.
