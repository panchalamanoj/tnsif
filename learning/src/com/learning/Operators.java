package com.learning;

public class Operators {
    public static void main(String[] args) {
        int a = 25, b = 7;

        // Arithmetic Operators
        int add = a + b;
        int sub = a - b;
        int mul = a * b;
        float div = (float) a / b; // cast to get decimal result
        int mod = a % b;

        System.out.println("Arithmetic Operators:");
        System.out.println("a + b = " + add);
        System.out.println("a - b = " + sub);
        System.out.println("a * b = " + mul);
        System.out.println("a / b = " + div);
        System.out.println("a % b = " + mod);

        // Relational Operators
        System.out.println("\nRelational Operators:");
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));

        // Logical Operators
        boolean x = false, y = true;
        System.out.println("\nLogical Operators:");
        System.out.println("x && y: " + (x && y));
        System.out.println("x || y: " + (x || y));
        System.out.println("!x: " + (!x));

        // Bitwise Operators
        System.out.println("\nBitwise Operators:");
        System.out.println("a & b = " + (a & b));
        System.out.println("a | b = " + (a | b));
        System.out.println("a ^ b = " + (a ^ b));
        System.out.println("~a = " + (~a));
        System.out.println("a << 1 = " + (a << 1));
        System.out.println("a >> 1 = " + (a >> 1));
        System.out.println("a >>> 1 = " + (a >>> 1));

        // Assignment Operators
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

        // Unary Operators
        System.out.println("\nUnary Operators:");
        int u = 8;
        System.out.println("u = " + u);
        System.out.println("++u = " + (++u)); // pre-increment
        System.out.println("u++ = " + (u++)); // post-increment
        System.out.println("After u++ = " + u);
        System.out.println("--u = " + (--u)); // pre-decrement
        System.out.println("u-- = " + (u--)); // post-decrement
        System.out.println("After u-- = " + u);
        System.out.println("-u = " + (-u));

        // Ternary Operator
        System.out.println("\nTernary Operator:");
        int max = (a > b) ? a : b;
        System.out.println("Max of a and b = " + max);
    }
}
 /** 
   output
  
Arithmetic Operators:
a + b = 32
a - b = 18
a * b = 175
a / b = 3.5714286
a % b = 4

Relational Operators:
a == b: false
a != b: true
a > b: true
a < b: false
a >= b: true
a <= b: false

Logical Operators:
x && y: false
x || y: true
!x: true

Bitwise Operators:
a & b = 1
a | b = 31
a ^ b = 30
~a = -26
a << 1 = 50
a >> 1 = 12
a >>> 1 = 12

Assignment Operators:
c = 12
c += 3 → 15
c -= 3 → 12
c *= 3 → 36
c /= 3 → 12
c %= 5 → 2

Unary Operators:
u = 8
++u = 9
u++ = 9
After u++ = 10
--u = 9
u-- = 9
After u-- = 8
-u = -8

Ternary Operator:
Max of a and b = 25

**/
