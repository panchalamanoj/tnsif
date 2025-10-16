package com.learning.Collections;

import java.util.*;

public class QueueExample {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();

        queue.add("Order1");
        queue.add("Order2");
        queue.add("Order3");

        System.out.println("Queue: " + queue);
        System.out.println("Removed: " + queue.poll());
        System.out.println("After poll(): " + queue);
        System.out.println("Peek: " + queue.peek());
        
    }
}


//output
//Queue: [Order1, Order2, Order3]
//Removed: Order1
//After poll(): [Order2, Order3]
//Peek: Order2
