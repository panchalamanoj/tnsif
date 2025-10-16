package com.learning.Collections;

import java.util.*;

public class SortedSetExample {
    public static void main(String[] args) {
        SortedSet<String> cities = new TreeSet<>();

        cities.add("Tokyo");
        cities.add("London");
        cities.add("Paris");

        System.out.println("SortedSet (ascending order): " + cities);
        System.out.println("First: " + cities.first());
        System.out.println("Last: " + cities.last());
    }
}


//output
//
//SortedSet (ascending order): [London, Paris, Tokyo]
//First: London
//Last: Tokyo
