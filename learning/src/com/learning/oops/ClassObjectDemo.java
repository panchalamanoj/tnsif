package com.learning.oops;

class Smartphone {
    String brand;
    String model;
    int storage;

    void displayDetails() {
        System.out.println("Brand: " + brand + ", Model: " + model + ", Storage: " + storage + " GB");
    }

    void upgradeStorage(int additional) {
        storage += additional;
        System.out.println(brand + " storage upgraded. New storage: " + storage + " GB");
    }
}

public class ClassObjectDemo {
    public static void main(String[] args) {
        Smartphone phone1 = new Smartphone();
        phone1.brand = "Samsung";
        phone1.model = "Galaxy S23";
        phone1.storage = 128;

        Smartphone phone2 = new Smartphone();
        phone2.brand = "iPhone";
        phone2.model = "15 Pro";
        phone2.storage = 256;

        phone1.displayDetails();
        phone1.upgradeStorage(128);

        phone2.displayDetails();
        phone2.upgradeStorage(256);
    }
}
