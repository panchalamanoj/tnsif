package com.learning.Collections;

import java.util.*;

public class QueueExample2 {
    public static void main(String[] args) {

        // Create a Queue using LinkedList implementation
        Queue<String> queue = new LinkedList<>();

        // Add elements to the queue (FIFO - First In, First Out)
        queue.add("Request1");
        queue.add("Request2");
        queue.add("Request3");

        System.out.println("Initial Queue: " + queue);

        // Peek: retrieves head (front) without removing
        System.out.println("Head of Queue (peek): " + queue.peek());

        // Poll: retrieves and removes head of the queue
        System.out.println("Removed Element (poll): " + queue.poll());

        System.out.println("Queue after poll(): " + queue);

        // Offer: adds element to the queue (returns false if fails)
        queue.offer("Request4");
        System.out.println("After offer(Request4): " + queue);

        // Iterate through elements
        System.out.println("Iterating Queue:");
        for (String req : queue) {
            System.out.println(" - " + req);
        }

        // Remove all elements
        queue.clear();
        System.out.println("Queue after clear(): " + queue);
    }
}


//output
//
//Initial Queue: [Request1, Request2, Request3]
//Head of Queue (peek): Request1
//Removed Element (poll): Request1
//Queue after poll(): [Request2, Request3]
//After offer(Request4): [Request2, Request3, Request4]
//Iterating Queue:
// - Request2
// - Request3
// - Request4
//Queue after clear(): []
