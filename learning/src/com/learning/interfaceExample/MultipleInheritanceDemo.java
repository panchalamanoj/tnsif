package com.learning.interfaceExample;

//First interface
interface Flyable {
 void fly();
}

//Second interface
interface Swimmable {
 void swim();
}

//Class implementing multiple interfaces
class Duck implements Flyable, Swimmable {
 public void fly() {
     System.out.println("Duck is flying");
 }

 public void swim() {
     System.out.println("Duck is swimming");
 }
}

//Main class
public class MultipleInheritanceDemo {
 public static void main(String[] args) {
     Duck myDuck = new Duck();
     myDuck.fly();
     myDuck.swim();
 }
}


//output
//
//Duck is flying
//Duck is swimming
