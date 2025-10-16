package com.learning.inheritance;

class ElectronicDevice {
    void turnOn() {
        System.out.println("I can turn on.");
    }
}

class Laptop extends ElectronicDevice {
    void code() {
        System.out.println("I can code.");
    }
}

class Tablet extends ElectronicDevice {
    void draw() {
        System.out.println("I can draw.");
    }
}

public class HierarchicalInheritance {
    public static void main(String[] args) {
        Laptop l = new Laptop();
        Tablet t = new Tablet();
        l.turnOn(); l.code();
        t.turnOn(); t.draw();
    }
}


//output 
//
//I can turn on.
//I can code.
//I can turn on.
//I can draw.

