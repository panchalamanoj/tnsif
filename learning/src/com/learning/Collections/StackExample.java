package com.learning.Collections;

import java.util.*;

public class StackExample {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();

        stack.push("Java");
        stack.push("Python");
        stack.push("JavaScript");

        System.out.println("Stack Elements: " + stack);

        System.out.println("Top Element (peek): " + stack.peek());
        System.out.println("Popped Element: " + stack.pop());
        System.out.println("After Pop: " + stack);
    }
}


//output
//
//Stack Elements: [Java, Python, JavaScript]
//Top Element (peek): JavaScript
//Popped Element: JavaScript
//After Pop: [Java, Python]
