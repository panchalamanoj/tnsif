package com.learning.Collections;
import java.util.*;

public class VectorExample {
    public static void main(String[] args) {
        Vector<Integer> vector = new Vector<>();

        vector.add(50);
        vector.add(100);
        vector.add(150);
        vector.add(100); // duplicates allowed

        System.out.println("Vector Elements: " + vector);

        vector.remove(1);
        System.out.println("After Removing index 1: " + vector);

        System.out.println("Element at index 1: " + vector.get(1));
        System.out.println("Capacity: " + vector.capacity());
    }
}

//output
//
//Vector Elements: [50, 100, 150, 100]
//After Removing index 1: [50, 150, 100]
//Element at index 1: 150
//Capacity: 10
