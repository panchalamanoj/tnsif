package com.learning.inheritance;


//Base class
class Device {
void powerOn() {
   System.out.println("I am a Device.");
}
}

//Intermediate class 1 (Single inheritance)
class Smartphone1 extends Device {
void call() {
   System.out.println("I can make calls.");
}
}

//Intermediate class 2 (Single inheritance)
class Camera extends Device {
void capture() {
   System.out.println("I can capture photos.");
}
}

//Derived class combining features (via composition)
class SmartphoneCamera {
Smartphone1 phonePart = new Smartphone1();
Camera cameraPart = new Camera();

void powerOn() {
   phonePart.powerOn(); // Device part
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


//output 

//I am a Device.
//I can make calls.
//I can capture photos.
