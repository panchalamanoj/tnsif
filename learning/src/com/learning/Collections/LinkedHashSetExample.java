package com.learning.Collections;

import java.util.*;

public class LinkedHashSetExample {
    public static void main(String[] args) {
        LinkedHashSet<String> set = new LinkedHashSet<>();

        set.add("First");
        set.add("Second");
        set.add("Third");
        set.add("First"); // duplicate ignored

        System.out.println("LinkedHashSet (Insertion Order): " + set);

        set.remove("Second");
        System.out.println("After Removal: " + set);
    }
}
