package com.learning.StreamApiPrograms;

import java.util.stream.IntStream;

public class ParallelStreamExample {
    public static void main(String[] args) {
        IntStream.range(10, 20)
                .parallel()
                .forEach(n -> System.out.println(Thread.currentThread().getName() + " : " + n));
    }
}