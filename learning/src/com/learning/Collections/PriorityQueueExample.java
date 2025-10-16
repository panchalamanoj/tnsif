package com.learning.Collections;

import java.util.*;

public class PriorityQueueExample {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.add(45);
        pq.add(15);
        pq.add(60);
        pq.add(25);

        System.out.println("PriorityQueue Elements: " + pq);
        System.out.println("Peek (smallest element): " + pq.peek());

        pq.poll(); // removes head (smallest)
        System.out.println("After Poll: " + pq);

        // Descending order queue
        PriorityQueue<Integer> maxPQ = new PriorityQueue<>(Collections.reverseOrder());
        maxPQ.addAll(Arrays.asList(15, 25, 8, 20));
        System.out.println("Max PriorityQueue: " + maxPQ);
    }
}



//output
//
//PriorityQueue Elements: [15, 25, 60, 45]
//Peek (smallest element): 15
//After Poll: [25, 45, 60]
//Max PriorityQueue: [25, 20, 8, 15]
