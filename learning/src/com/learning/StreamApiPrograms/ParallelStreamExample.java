package com.learning.StreamApiPrograms;


import java.util.stream.IntStream;

public class ParallelStreamExample {
    public static void main(String[] args) {
        IntStream.range(10, 20)
                .parallel()
                .forEach(n -> System.out.println(Thread.currentThread().getName() + " : " + n));
    }
}


/*
 * output
 * 
 * ForkJoinPool.commonPool-worker-3 : 12 ForkJoinPool.commonPool-worker-3 : 19
 * ForkJoinPool.commonPool-worker-7 : 11 ForkJoinPool.commonPool-worker-5 : 14
 * main : 16 ForkJoinPool.commonPool-worker-4 : 15
 * ForkJoinPool.commonPool-worker-6 : 17 ForkJoinPool.commonPool-worker-1 : 13
 * ForkJoinPool.commonPool-worker-2 : 18
 */