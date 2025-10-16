package com.learning.Collections;

import java.util.*;

public class LinkedListExample {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();

        list.add("X");
        list.add("Y");
        list.add("Z");
        list.addFirst("Begin");
        list.addLast("Finish");

        System.out.println("LinkedList Elements: " + list);

        list.removeFirst();
        System.out.println("After removeFirst(): " + list);

        System.out.println("First Element: " + list.getFirst());
        System.out.println("Last Element: " + list.getLast());
    }
}


//output
//
//LinkedList Elements: [Begin, X, Y, Z, Finish]
//After removeFirst(): [X, Y, Z, Finish]
//First Element: X
//Last Element: Finish
