package com.learning.keywords;

class Building {
    final int floors = 10;

    final void displayType() {
        System.out.println("This is a commercial building");
    }
}

class Office extends Building {
}

public class FinalKeywordDemo {
    public static void main(String[] args) {
        Building b = new Building();
        System.out.println("Floors: " + b.floors);
        b.displayType();
    }
}

