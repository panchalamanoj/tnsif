package com.learning.controlStatements;



public class jumpStatement {

    public static void main(String[] args) {
        
        // 1. BREAK example
        System.out.print("BREAK example: ");
        for (int i = 5; i <= 50; i += 5) {
            if (i == 30) {
                break; // exits loop when i == 30
            }
            System.out.print(i + " ");
        }
        System.out.println();

        // 2. CONTINUE example
        System.out.print("CONTINUE example: ");
        for (int j = 2; j <= 10; j += 2) {
            if (j == 6) {
                continue; // skips the rest of this iteration
            }
            System.out.print(j + " ");
        }
        System.out.println();
    }
}


//sample output
//
//BREAK example: 5 10 15 20 25 
//CONTINUE example: 2 4 8 10 
//

