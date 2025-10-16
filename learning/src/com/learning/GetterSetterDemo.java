package com.learning;

class Book {
    private int bookId;
    private String title;
    private double price;

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Invalid price. Must be non-negative.");
        }
    }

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

        b.setPrice(-50);
        System.out.println("Updated Price: " + b.getPrice());
    }
}

