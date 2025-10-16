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

        pq.poll();
        System.out.println("After Poll: " + pq);

        PriorityQueue<Integer> maxPQ = new PriorityQueue<>(Collections.reverseOrder());
        maxPQ.addAll(Arrays.asList(15, 25, 8, 20));
        System.out.println("Max PriorityQueue: " + maxPQ);
    }
}
