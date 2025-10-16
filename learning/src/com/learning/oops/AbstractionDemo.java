package com.learning.oops;

//Abstract class
abstract class Subscription {
 protected String planName;
 protected double price;

 public Subscription(String planName, double price) {
     this.planName = planName;
     this.price = price;
 }

 public abstract void activate();  // abstract method

 public void showDetails() {   // concrete method
     System.out.println("Plan: " + planName + ", Price: $" + price);
 }
}

//Subclass for Monthly subscription
class MonthlyPlan extends Subscription {

 private int validity;

 public MonthlyPlan(String planName, double price, int validity) {
     super(planName, price);
     this.validity = validity;
 }

 @Override
 public void activate() {
     System.out.println("Activated " + planName + " for " + validity + " days at $" + price);
 }
}

//Subclass for Annual subscription
class AnnualPlan extends Subscription {

 private double discount;

 public AnnualPlan(String planName, double price, double discount) {
     super(planName, price);
     this.discount = discount;
 }

 @Override
 public void activate() {
     System.out.println("Activated " + planName + " for 1 year at $" + price + " (discount: " + discount + "%)");
 }
}

//Main class
public class AbstractionDemo {
 public static void main(String[] args) {
     Subscription s1 = new MonthlyPlan("Basic Plan", 9.99, 30);
     s1.showDetails();
     s1.activate();

     Subscription s2 = new AnnualPlan("Premium Plan", 99.99, 20);
     s2.showDetails();
     s2.activate();
 }
}

/*
 * output
 * 
 * Plan: Basic Plan, Price: $9.99 Activated Basic Plan for 30 days at $9.99
 * Plan: Premium Plan, Price: $99.99 Activated Premium Plan for 1 year at $99.99 (discount: 20.0%)
 * 
 */