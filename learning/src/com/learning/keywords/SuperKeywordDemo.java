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
        System.out.println("Dog color: " + color);
        System.out.println("Animal color: " + super.color);
    }

    void eat() {
        System.out.println("Dog is eating...");
        super.eat();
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
        System.out.println("Mango taste: " + taste);
        System.out.println("Fruit taste: " + super.taste);
    }

    void nutrition() {
        System.out.println("Mango has Vitamin C...");
        super.nutrition();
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
