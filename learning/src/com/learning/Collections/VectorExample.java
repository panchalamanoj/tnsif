package com.learning.Collections;

import java.util.*;

public class VectorExample {
    public static void main(String[] args) {
        Vector<Integer> vector = new Vector<>();

        vector.add(50);
        vector.add(100);
        vector.add(150);
        vector.add(100);

        System.out.println("Vector Elements: " + vector);

        vector.remove(1);
        System.out.println("After Removing index 1: " + vector);

        System.out.println("Element at index 1: " + vector.get(1));
        System.out.println("Capacity: " + vector.capacity());
    }
}
