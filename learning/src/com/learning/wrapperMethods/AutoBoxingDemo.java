package com.learning.wrapperMethods;

public class AutoBoxingDemo {
    public static void main(String[] args) {
        int a = 42;
        char c = 'M';
        double d = 99.99;

        Integer aObj = a;
        Character cObj = c;
        Double dObj = d;

        System.out.println("Autoboxing:");
        System.out.println("Integer object: " + aObj);
        System.out.println("Character object: " + cObj);
        System.out.println("Double object: " + dObj);
    }
}
