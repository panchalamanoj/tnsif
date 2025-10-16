package com.learning;

class Book {
    private int bookId;
    private String title;
    private double price;

    // Getter for bookId
    public int getBookId() {
        return bookId;
    }

    // Setter for bookId
    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    // Getter for title
    public String getTitle() {
        return title;
    }

    // Setter for title
    public void setTitle(String title) {
        this.title = title;
    }

    // Getter for price
    public double getPrice() {
        return price;
    }

    // Setter for price
    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Invalid price. Must be non-negative.");
        }
    }

    // Method to display book details
    public void display() {
        System.out.println("Book ID: " + bookId + ", Title: " + title + ", Price: " + price);
    }
}

public class GetterSetterDemo {
    public static void main(String[] args) {
        Book b = new Book();
        b.setBookId(501);
        b.setTitle("Java Programming");
        b.setPrice(599.99);

        b.display();

        b.setPrice(-50); // Invalid price
        System.out.println("Updated Price: " + b.getPrice());
    }
}

/*
 * output
 * 
 * Book ID: 501, Title: Java Programming, Price: 599.99 Invalid price. Must be non-negative.
 * Updated Price: 599.99
 */

