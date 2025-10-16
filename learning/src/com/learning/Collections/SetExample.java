package com.learning.Collections;

import java.util.*;

public class SetExample {
    public static void main(String[] args) {
        Set<String> languages = new HashSet<>();

        languages.add("Java");
        languages.add("Python");
        languages.add("C++");
        languages.add("Java"); // duplicate ignored

        System.out.println("Set Elements: " + languages);
    }
}

//
//output
//
//Set Elements: [Java, C++, Python]
