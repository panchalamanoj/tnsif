package com.learning.keywords;

class Animal {
    String color = "White";

    void eat() {
        System.out.println("Animal is eating...");
    }
}

class Dog extends Animal {
    String color = "Black";

    void printColor() {
        System.out.println("Dog color: " + color);       // child variable
        System.out.println("Animal color: " + super.color); // parent variable
    }

    void eat() {
        System.out.println("Dog is eating...");
        super.eat(); // calls parent method
    }
}

class Fruit {
    String taste = "Sweet";

    void nutrition() {
        System.out.println("Fruit has vitamins...");
    }
}

class Mango extends Fruit {
    String taste = "Very Sweet";

    void printTaste() {
        System.out.println("Mango taste: " + taste);       // child variable
        System.out.println("Fruit taste: " + super.taste); // parent variable
    }

    void nutrition() {
        System.out.println("Mango has Vitamin C...");
        super.nutrition(); // calls parent method
    }
}

public class SuperKeywordDemo {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.printColor();
        d.eat();

        Mango m = new Mango();
        m.printTaste();
        m.nutrition();
    }
}


//output 
//
//Dog color: Black
//Animal color: White
//Dog is eating...
//Animal is eating...
//Mango taste: Very Sweet
//Fruit taste: Sweet
//Mango has Vitamin C...
//Fruit has vitamins...
