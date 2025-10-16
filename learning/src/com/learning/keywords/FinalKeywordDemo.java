package com.learning.keywords;


class Building {
 final int floors = 10; // constant value

 final void displayType() {
     System.out.println("This is a commercial building");
 }
}

//Cannot extend because Building is final
class Office extends Building {
 // ❌ This would cause error because displayType() is final
 // void displayType() {}
}

public class FinalKeywordDemo {
 public static void main(String[] args) {
     Building b = new Building();
     System.out.println("Floors: " + b.floors);
     b.displayType();
 }
}

