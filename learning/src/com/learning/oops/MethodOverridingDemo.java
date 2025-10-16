package com.learning.oops;

class Vehicle {
    public void move() {
        System.out.println("Vehicle is moving...");
    }

    public void fuel() {
        System.out.println("Vehicle uses standard fuel.");
    }
}

class ElectricCar extends Vehicle {
    @Override
    public void fuel() {
        System.out.println("Electric car uses battery power.");
    }

    @Override
    public void move() {
        System.out.println("Electric car is moving silently.");
    }
}

public class MethodOverridingDemo {
    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        v.move();
        v.fuel();

        ElectricCar ec = new ElectricCar();
        ec.move();
        ec.fuel();

        Vehicle v2 = new ElectricCar();
        v2.move();
        v2.fuel();
    }
}


/*
 * output
 * 
 * Vehicle is moving... Vehicle uses standard fuel. Electric car is moving silently.
 * Electric car uses battery power. Electric car is moving silently.
 * Electric car uses battery power.
 */