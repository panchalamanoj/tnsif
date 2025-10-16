package com.learning.lambdaExpressions;

public class LambdaExample3 {
    public static void main(String[] args) {
        Calculator subtract = (a, b) -> a - b;
        Calculator divide = (a, b) -> a / b;

        System.out.println("Subtraction: " + subtract.operate(50, 20));
        System.out.println("Division: " + divide.operate(100, 4));
    }
}

/*
 * output
 * 
 * Subtraction: 30 Division: 25
 */