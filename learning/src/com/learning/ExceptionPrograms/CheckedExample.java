package com.learning.ExceptionPrograms;

import java.io.FileReader;
import java.io.IOException;

public class CheckedExample {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("nonexistent.txt");
            System.out.println("File opened successfully!");
        } catch (IOException e) {
            System.out.println("⚠ Checked Exception caught: " + e.getMessage());
        }
    }
}