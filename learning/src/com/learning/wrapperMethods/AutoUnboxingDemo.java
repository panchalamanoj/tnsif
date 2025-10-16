package com.learning.wrapperMethods;

public class AutoUnboxingDemo {
    public static void main(String[] args) {
        // Wrapper objects
        Integer aObj = Integer.valueOf(250);
        Character cObj = Character.valueOf('Z');
        Double dObj = Double.valueOf(88.75);

        // Auto-unboxing: compiler automatically converts wrapper → primitive
        int a = aObj;
        char c = cObj;
        double d = dObj;

        System.out.println("Auto-unboxing:");
        System.out.println("int value: " + a);
        System.out.println("char value: " + c);
        System.out.println("double value: " + d);
    }
}