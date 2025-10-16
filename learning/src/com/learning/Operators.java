package com.learning;

public class Operators {
    public static void main(String[] args) {
        int a = 25, b = 7;

        int add = a + b;
        int sub = a - b;
        int mul = a * b;
        float div = (float) a / b;
        int mod = a % b;

        System.out.println("Arithmetic Operators:");
        System.out.println("a + b = " + add);
        System.out.println("a - b = " + sub);
        System.out.println("a * b = " + mul);
        System.out.println("a / b = " + div);
        System.out.println("a % b = " + mod);

        System.out.println("\nRelational Operators:");
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));

        boolean x = false, y = true;
        System.out.println("\nLogical Operators:");
        System.out.println("x && y: " + (x && y));
        System.out.println("x || y: " + (x || y));
        System.out.println("!x: " + (!x));

        System.out.println("\nBitwise Operators:");
        System.out.println("a & b = " + (a & b));
        System.out.println("a | b = " + (a | b));
        System.out.println("a ^ b = " + (a ^ b));
        System.out.println("~a = " + (~a));
        System.out.println("a << 1 = " + (a << 1));
        System.out.println("a >> 1 = " + (a >> 1));
        System.out.println("a >>> 1 = " + (a >>> 1));

        System.out.println("\nAssignment Operators:");
        int c = 12;
        System.out.println("c = " + c);
        c += 3;
        System.out.println("c += 3 → " + c);
        c -= 3;
        System.out.println("c -= 3 → " + c);
        c *= 3;
        System.out.println("c *= 3 → " + c);
        c /= 3;
        System.out.println("c /= 3 → " + c);
        c %= 5;
        System.out.println("c %= 5 → " + c);

        System.out.println("\nUnary Operators:");
        int u = 8;
        System.out.println("u = " + u);
        System.out.println("++u = " + (++u));
        System.out.println("u++ = " + (u++));
        System.out.println("After u++ = " + u);
        System.out.println("--u = " + (--u));
        System.out.println("u-- = " + (u--));
        System.out.println("After u-- = " + u);
        System.out.println("-u = " + (-u));

        System.out.println("\nTernary Operator:");
        int max = (a > b) ? a : b;
        System.out.println("Max of a and b = " + max);
    }
}
