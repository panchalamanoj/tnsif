package com.learning.Collections;

import java.util.*;

public class TreeSetExample {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>();

        set.add(75);
        set.add(25);
        set.add(50);
        set.add(25); // duplicate ignored

        System.out.println("TreeSet (Sorted Order): " + set);
        System.out.println("First: " + set.first());
        System.out.println("Last: " + set.last());
        System.out.println("Higher(40): " + set.higher(40));
    }
}

//
//output
//
//
//TreeSet (Sorted Order): [25, 50, 75]
//First: 25
//Last: 75
//Higher(40): 50
