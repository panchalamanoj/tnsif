package com.learning.wrapperMethods;


public class AutoBoxingDemo {
    public static void main(String[] args) {
        // Primitives
        int a = 42;
        char c = 'M';
        double d = 99.99;

        // Autoboxing: compiler automatically converts primitive → wrapper
        Integer aObj = a;
        Character cObj = c;
        Double dObj = d;

        System.out.println("Autoboxing:");
        System.out.println("Integer object: " + aObj);
        System.out.println("Character object: " + cObj);
        System.out.println("Double object: " + dObj);
    }
}


//output 
//
//Autoboxing:
//Integer object: 42
//Character object: M
//Double object: 99.99
