package com.learning;

public class ArmstrongNUmber {
    public static void main(String[] args) {
        System.out.println("Armstrong numbers between 1 and 500 are:");

        for (int num = 1; num <= 500; num++) {
            if (isArmstrong(num)) {
                System.out.print(num + " ");
            }
        }
    }

    public static boolean isArmstrong(int num) {
        int original = num;
        int sum = 0;

        int digits = String.valueOf(num).length();

        int temp = num;
        while (temp > 0) {
            int digit = temp % 10;
            sum += Math.pow(digit, digits);
            temp /= 10;
        }

        return sum == original;
    }
}
