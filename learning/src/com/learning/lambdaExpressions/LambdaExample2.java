package com.learning.lambdaExpressions;


public class LambdaExample2 {
    public static void main(String[] args) {
        Greeting greet = name -> System.out.println("Welcome, " + name + "!");
        greet.sayHello("Rajesh");
    }

}

//output
//
//Welcome, Rajesh!
