package com.learning.Collections;

import java.util.*;

public class HashSetExample {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();

        set.add("Lion");
        set.add("Tiger");
        set.add("Elephant");
        set.add("Lion"); // duplicate ignored

        System.out.println("HashSet Elements: " + set);

        set.remove("Tiger");
        System.out.println("After Removal: " + set);
    }
}


//output
//
//HashSet Elements: [Lion, Elephant, Tiger]
//After Removal: [Lion, Elephant]
