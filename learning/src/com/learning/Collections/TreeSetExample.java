package com.learning.Collections;

import java.util.*;

public class TreeSetExample {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>();

        set.add(75);
        set.add(25);
        set.add(50);
        set.add(25);

        System.out.println("TreeSet (Sorted Order): " + set);
        System.out.println("First: " + set.first());
        System.out.println("Last: " + set.last());
        System.out.println("Higher(40): " + set.higher(40));
    }
}
