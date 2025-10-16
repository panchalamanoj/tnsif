package com.learning.oops;


//Define a class
class Smartphone {
 // Data members (fields / attributes)
 String brand;
 String model;
 int storage;

 // Method to display phone details
 void displayDetails() {
     System.out.println("Brand: " + brand + ", Model: " + model + ", Storage: " + storage + " GB");
 }

 // Method to upgrade storage
 void upgradeStorage(int additional) {
     storage += additional;
     System.out.println(brand + " storage upgraded. New storage: " + storage + " GB");
 }
}

//Main class
public class ClassObjectDemo {
 public static void main(String[] args) {
     // Create first object
     Smartphone phone1 = new Smartphone();
     phone1.brand = "Samsung";
     phone1.model = "Galaxy S23";
     phone1.storage = 128;

     // Create second object
     Smartphone phone2 = new Smartphone();
     phone2.brand = "iPhone";
     phone2.model = "15 Pro";
     phone2.storage = 256;

     // Use methods
     phone1.displayDetails();
     phone1.upgradeStorage(128);

     phone2.displayDetails();
     phone2.upgradeStorage(256);
 }
}


//sample output
//
//Brand: Samsung, Model: Galaxy S23, Storage: 128 GB
//Samsung storage upgraded. New storage: 256 GB
//Brand: iPhone, Model: 15 Pro, Storage: 256 GB
//iPhone storage upgraded. New storage: 512 GB
