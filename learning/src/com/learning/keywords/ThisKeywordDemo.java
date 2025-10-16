package com.learning.keywords;

class Product {
    int productId;
    String productName;

    Product(int productId, String productName) {
        this.productId = productId;       // "this" refers to current object
        this.productName = productName;
    }

    void display() {
        System.out.println(productId + " " + productName);
    }
}

public class ThisKeywordDemo {
    public static void main(String[] args) {
        Product p1 = new Product(501, "Laptop");
        Product p2 = new Product(502, "Mouse");

        p1.display();
        p2.display();
    }
}


//output 
//
//501 Laptop
//502 Mouse
