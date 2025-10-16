package com.learning.controlStatements;

public class loopsStatement {

    public static void main(String[] args) {
        
        // 1. FOR loop
        System.out.print("FOR loop: ");
        for (int i = 2; i <= 10; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();

        // 2. WHILE loop
        System.out.print("WHILE loop: ");
        int j = 10;
        while (j <= 50) {
            System.out.print(j + " ");
            j += 10;
        }
        System.out.println();

        // 3. DO-WHILE loop
        System.out.print("DO-WHILE loop: ");
        int k = 3;
        do {
            System.out.print(k + " ");
            k += 3;
        } while (k <= 15);
        System.out.println();

        // 4. FOR-EACH loop
        System.out.print("FOR-EACH loop: ");
        int[] scores = {85, 92, 78, 95, 88};
        for (int score : scores) {
            System.out.print(score + " ");
        }
        System.out.println();
    }
}

//sample output
//
//FOR loop: 2 4 6 8 10 
//WHILE loop: 10 20 30 40 50 
//DO-WHILE loop: 3 6 9 12 15 
//FOR-EACH loop: 85 92 78 95 88 
//
