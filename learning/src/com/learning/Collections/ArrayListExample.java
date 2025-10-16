package com.learning.Collections;

import java.util.*;

public class ArrayListExample {
    public static void main(String[] args) {
        // Collection interface (using ArrayList as implementation)
        Collection<String> colors = new ArrayList<>();

        colors.add("Blue");
        colors.add("Green");
        colors.add("Yellow");

        System.out.println("Collection Elements: " + colors);

        colors.remove("Green");
        System.out.println("After Removal: " + colors);

        System.out.println("Contains Blue? " + colors.contains("Blue"));
        System.out.println("Size: " + colors.size());
    }
}

//output
//
//Collection Elements: [Blue, Green, Yellow]
//After Removal: [Blue, Yellow]
//Contains Blue? true
//Size: 2