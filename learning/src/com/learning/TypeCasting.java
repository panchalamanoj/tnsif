package com.learning;

public class TypeCasting {

    public static void main(String[] args) {
        
        int intVal = 50;
        double doubleVal = intVal;
        long longVal = intVal;
        float floatVal = intVal;
        
        System.out.println("Widening Casting (Automatic):");
        System.out.println("int value: " + intVal);
        System.out.println("int → double: " + doubleVal);
        System.out.println("int → long: " + longVal);
        System.out.println("int → float: " + floatVal);

        double d = 15.89;
        int i = (int) d;
        char c = (char) i;

        System.out.println("\nNarrowing Casting (Manual):");
        System.out.println("double value: " + d);
        System.out.println("double → int: " + i);
        System.out.println("\nint → char: " + c);

        char letter = 'Z';  
        int ascii = letter;
        System.out.println("\nCharacter Casting:");
        System.out.println("char value: " + letter);
        System.out.println("char → int (ASCII): " + ascii);

        int x = 17;
        int y = 4;
        double result = (double) x / y;
        System.out.println("\nMixed Example:");
        System.out.println("Without casting: " + (x / y));
        System.out.println("With casting: " + result);
    }
}