package com.learning.StreamApiPrograms;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TerminalOperations {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 10, 15, 20, 25, 30);

        numbers.stream().forEach(System.out::println);

        List<Integer> multiplesOfFive = numbers.stream()
                .filter(n -> n % 5 == 0 && n > 10)
                .collect(Collectors.toList());
        System.out.println("Multiples > 10: " + multiplesOfFive);

        long count = numbers.stream().filter(n -> n > 18).count();
        System.out.println("Numbers > 18: " + count);

        int sum = numbers.stream().reduce(0, Integer::sum);
        System.out.println("Sum: " + sum);

        boolean allGreaterThanZero = numbers.stream().allMatch(n -> n > 0);
        System.out.println("All Greater Than Zero? " + allGreaterThanZero);
    }
}