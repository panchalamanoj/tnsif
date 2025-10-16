package com.learning.controlStatements;

public class jumpStatement {

    public static void main(String[] args) {
        
        System.out.print("BREAK example: ");
        for (int i = 5; i <= 50; i += 5) {
            if (i == 30) {
                break;
            }
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.print("CONTINUE example: ");
        for (int j = 2; j <= 10; j += 2) {
            if (j == 6) {
                continue;
            }
            System.out.print(j + " ");
        }
        System.out.println();
    }
}

