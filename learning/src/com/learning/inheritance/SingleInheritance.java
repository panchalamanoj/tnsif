package com.learning.inheritance;


class Bird {
    void fly() {
        System.out.println("I can fly.");
    }
}

class Sparrow extends Bird {
    void chirp() {
        System.out.println("I can chirp.");
    }
}

public class SingleInheritance {
    public static void main(String[] args) {
        Sparrow s = new Sparrow();
        s.fly();  // from Bird
        s.chirp(); // from Sparrow
    }
}

//
//output 
//
//I can fly.
//I can chirp.
//
//
