package com.learning.StreamApiPrograms;

import java.util.Arrays;
import java.util.List;

public class ParallelOrderProcessing {
    public static void main(String[] args) {

        List<String> books = Arrays.asList(
                "Book#2001 - Java Programming",
                "Book#2002 - Python Basics",
                "Book#2003 - Data Structures",
                "Book#2004 - Web Development",
                "Book#2005 - Machine Learning"
        );

        System.out.println("Processing Books in Parallel:\n");

        books.parallelStream()
              .forEach(book -> {
                  System.out.println(" processing " + book);
//                  System.out.println(Thread.currentThread().getName() + " processing " + book);
                  simulateProcessingTime();
              });

        System.out.println("\nAll books processed successfully!");
    }

    // Simulate some delay to mimic real processing (like indexing, validation, etc.)
    private static void simulateProcessingTime() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}


/*
 * output
 * 
 * 
 * Processing Books in Parallel:
 * 
 * processing Book#2001 - Java Programming 
 * processing Book#2004 - Web Development 
 * processing Book#2005 - Machine Learning 
 * processing Book#2002 - Python Basics 
 * processing Book#2003 - Data Structures
 * 
 * All books processed successfully!
 * 
 * 
 * 
 */