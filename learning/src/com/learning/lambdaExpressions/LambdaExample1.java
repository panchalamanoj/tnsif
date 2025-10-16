package com.learning.lambdaExpressions;



public class LambdaExample1 {
    public static void main(String[] args) {
        Runnable greet = () -> System.out.println("Greetings from Lambda Expression!");
        greet.run();
    }
}


/*
 * output
 * 
 * Greetings from Lambda Expression!
 */