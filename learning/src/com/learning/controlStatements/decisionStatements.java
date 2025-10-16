package com.learning.controlStatements;

import java.util.Scanner;

public class decisionStatements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number for IF example: ");
        int number = sc.nextInt();
        if (number < 0) {
            System.out.println("IF: " + number + " is negative.");
        }

        System.out.print("\nEnter a number for IF-ELSE example: ");
        int number2 = sc.nextInt();
        if (number2 % 2 == 0) {
            System.out.println("IF-ELSE: " + number2 + " is even.");
        } else {
            System.out.println("IF-ELSE: " + number2 + " is odd.");
        }

        System.out.print("\nEnter your score for IF-ELSE-IF example: ");
        int score = sc.nextInt();
        if (score >= 80) {
            System.out.println("IF-ELSE-IF: Excellent");
        } else if (score >= 60) {
            System.out.println("IF-ELSE-IF: Good");
        } else if (score >= 40) {
            System.out.println("IF-ELSE-IF: Average");
        } else {
            System.out.println("IF-ELSE-IF: Poor");
        }

        System.out.print("\nEnter a number (1-12) for SWITCH example: ");
        int month = sc.nextInt();
        switch (month) {
            case 1:
                System.out.println("SWITCH: January");
                break;
            case 2:
                System.out.println("SWITCH: February");
                break;
            case 3:
                System.out.println("SWITCH: March");
                break;
            case 4:
                System.out.println("SWITCH: April");
                break;
            case 5:
                System.out.println("SWITCH: May");
                break;
            case 6:
                System.out.println("SWITCH: June");
                break;
            case 7:
                System.out.println("SWITCH: July");
                break;
            default:
                System.out.println("SWITCH: Invalid month");
        }

        sc.close();
    }
}
