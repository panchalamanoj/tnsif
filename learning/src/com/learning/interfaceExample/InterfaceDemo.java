package com.learning.interfaceExample;

interface Shape {
    void draw();
    void calculateArea();
}

class Circle implements Shape {
    public void draw() {
        System.out.println("Drawing Circle");
    }
    public void calculateArea() {
        System.out.println("Calculating Circle Area");
    }
}

public class InterfaceDemo {
    public static void main(String[] args) {
        Shape s = new Circle();
        s.draw();
        s.calculateArea();
    }
}
