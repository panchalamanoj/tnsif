package com.learning.Collections;

import java.util.*;

public class ArrayListExample {
    public static void main(String[] args) {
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