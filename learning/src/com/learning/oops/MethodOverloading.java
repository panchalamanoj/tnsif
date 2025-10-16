package com.learning.oops;


class MathOperations {
    int multiply(int a, int b) {
        return a * b;
    }
    double multiply(double a, double b) {
        return a * b;
    }
}

public class MethodOverloading {
    public static void main(String[] args) {
        MathOperations math = new MathOperations();
        System.out.println(math.multiply(8, 12));      
        System.out.println(math.multiply(4.5, 3.2));  
    }
}



//output 
//
//96
//14.4
