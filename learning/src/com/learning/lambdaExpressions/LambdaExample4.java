package com.learning.lambdaExpressions;

public class LambdaExample4 {
    public static void main(String[] args) {
        Square square = (n) -> {
            return n * n;
        };
        System.out.println("Square of 9: " + square.calculate(9));
    }
}

/*
 * output
 * 
 * Square of 9: 81
 */