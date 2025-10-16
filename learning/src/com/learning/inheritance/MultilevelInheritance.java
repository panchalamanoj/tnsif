package com.learning.inheritance;


class Vehicle1 {
    void start() {
        System.out.println("I can start.");
    }
}

class Car1 extends Vehicle1 {
    void drive() {
        System.out.println("I can drive.");
    }
}

class SportsCar extends Car1 {
    void turboBoost() {
        System.out.println("I am a sports car, I have turbo boost.");
    }
}

public class MultilevelInheritance {
    public static void main(String[] args) {
        SportsCar sc = new SportsCar();
        sc.start();   
        sc.drive();  
        sc.turboBoost();  
    }
}



//output 
//
//I can start.
//I can drive.
//I am a sports car, I have turbo boost.


