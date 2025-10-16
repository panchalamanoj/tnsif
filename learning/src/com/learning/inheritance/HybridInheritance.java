package com.learning.inheritance;

class Device {
    void powerOn() {
        System.out.println("I am a Device.");
    }
}

class Smartphone1 extends Device {
    void call() {
        System.out.println("I can make calls.");
    }
}

class Camera extends Device {
    void capture() {
        System.out.println("I can capture photos.");
    }
}

class SmartphoneCamera {
    Smartphone1 phonePart = new Smartphone1();
    Camera cameraPart = new Camera();

    void powerOn() {
        phonePart.powerOn();
    }

    void call() {
        phonePart.call();
    }

    void capture() {
        cameraPart.capture();
    }
}

public class HybridInheritance {
    public static void main(String[] args) {
        SmartphoneCamera sc = new SmartphoneCamera();
        sc.powerOn(); 
        sc.call();  
        sc.capture();   
    }
}
