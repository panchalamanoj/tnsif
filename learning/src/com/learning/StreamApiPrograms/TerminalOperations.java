package com.learning.StreamApiPrograms;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TerminalOperations {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 10, 15, 20, 25, 30);

        // forEach
        numbers.stream().forEach(System.out::println);

        // collect
        List<Integer> multiplesOfFive = numbers.stream()
                .filter(n -> n % 5 == 0 && n > 10)
                .collect(Collectors.toList());
        System.out.println("Multiples > 10: " + multiplesOfFive);

        // count
        long count = numbers.stream().filter(n -> n > 18).count();
        System.out.println("Numbers > 18: " + count);

        // reduce (sum)
        int sum = numbers.stream().reduce(0, Integer::sum);
        System.out.println("Sum: " + sum);

        // anyMatch, allMatch
        boolean allGreaterThanZero = numbers.stream().allMatch(n -> n > 0);
        System.out.println("All Greater Than Zero? " + allGreaterThanZero);
    }
}

/*
 * output
 * 
 * 5 10 15 20 25 30 Multiples > 10: [15, 20, 25, 30] Numbers > 18: 3 Sum: 105 All Greater Than Zero? true
 * 
 */