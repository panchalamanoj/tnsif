package com.learning.StreamApiPrograms;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class CreateStreamExample {
    public static void main(String[] args) {
        // From Collection
        List<String> fruits = Arrays.asList("Apple", "Banana", "Cherry", "Mango");
        Stream<String> fruitStream = fruits.stream();
        fruitStream.forEach(System.out::println);

        // From Array
        Stream<Integer> priceStream = Arrays.stream(new Integer[]{50, 100, 150, 200, 250});
        priceStream.forEach(System.out::println);

        // Using Stream.of()
        Stream<String> techStream = Stream.of("React", "Angular", "Vue");
        techStream.forEach(System.out::println);
    }
}
/*
 * 
 * output
 * 
 * Apple Banana Cherry Mango 50 100 150 200 250 React Angular Vue
 * 
 */