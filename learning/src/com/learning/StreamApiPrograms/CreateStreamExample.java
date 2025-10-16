package com.learning.StreamApiPrograms;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class CreateStreamExample {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("Apple", "Banana", "Cherry", "Mango");
        Stream<String> fruitStream = fruits.stream();
        fruitStream.forEach(System.out::println);

        Stream<Integer> priceStream = Arrays.stream(new Integer[]{50, 100, 150, 200, 250});
        priceStream.forEach(System.out::println);

        Stream<String> techStream = Stream.of("React", "Angular", "Vue");
        techStream.forEach(System.out::println);
    }
}