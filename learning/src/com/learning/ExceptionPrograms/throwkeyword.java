package com.learning.ExceptionPrograms;

public class throwkeyword {
    public static void main(String[] args) {
        try {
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

    static void validateScore(int score) {
        if (score > 100) {
            throw new ArithmeticException("Score cannot exceed 100.");
        } else {
            System.out.println("✅ Score is valid: " + score);
        }
    }
}
