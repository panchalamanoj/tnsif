package com.learning.Collections;

import java.util.*;

public class QueueExample2 {
    public static void main(String[] args) {

        Queue<String> queue = new LinkedList<>();

        queue.add("Request1");
        queue.add("Request2");
        queue.add("Request3");

        System.out.println("Initial Queue: " + queue);

        System.out.println("Head of Queue (peek): " + queue.peek());

        System.out.println("Removed Element (poll): " + queue.poll());

        System.out.println("Queue after poll(): " + queue);

        queue.offer("Request4");
        System.out.println("After offer(Request4): " + queue);

        System.out.println("Iterating Queue:");
        for (String req : queue) {
            System.out.println(" - " + req);
        }

        queue.clear();
        System.out.println("Queue after clear(): " + queue);
    }
}
