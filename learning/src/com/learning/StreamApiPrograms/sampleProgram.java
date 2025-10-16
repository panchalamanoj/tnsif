package com.learning.StreamApiPrograms;

import java.util.Arrays;
import java.util.List;

public class sampleProgram {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(7, 14, 21, 28, 35, 42);

        numbers.stream()
               .filter(n -> n % 7 == 0 && n > 20)
               .forEach(System.out::println);
    }
}


/*
 * output
 * 
 * 21 28 35 42
 */
