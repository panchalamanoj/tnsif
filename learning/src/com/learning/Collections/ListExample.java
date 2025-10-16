package com.learning.Collections;

import java.util.*;

public class ListExample {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(10);
        numbers.add(30);

        System.out.println("List Elements: " + numbers);
        System.out.println("Element at index 1: " + numbers.get(1));

        numbers.set(2, 25);
        System.out.println("After set(2,25): " + numbers);

        List<Integer> scores = new ArrayList<>();

        scores.add(85);
        scores.add(92);
        scores.add(85);
        scores.add(78);

        System.out.println("List Elements: " + scores);
        System.out.println("Element at index 1: " + scores.get(1));

        scores.set(2, 88);
        System.out.println("After set(2,88): " + scores);
    }
}
