package com.learning.ExceptionPrograms;

import java.io.IOException;

public class throwsKeyword {
    public static void main(String[] args) {
        try {
            testMethod();
        } catch (IOException e) {
            System.out.println("⚠ Exception handled: " + e.getMessage());
        }
    }

    static void testMethod() throws IOException {
        throw new IOException("This is an IOException example.");
    }
}
