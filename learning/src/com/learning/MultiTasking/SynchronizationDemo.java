package com.learning.MultiTasking;

class Printer {
 synchronized void printDocument(int n) {  // synchronized method
     for (int i = 1; i <= 5; i++) {
         System.out.println(n * i);
         try { Thread.sleep(400); } catch (Exception e) { System.out.println(e); }
     }
 }
}

class MyThread1 extends Thread {
 Printer p;
 MyThread1(Printer p) { this.p = p; }
 public void run() { p.printDocument(3); }
}

class MyThread2 extends Thread {
 Printer p;
 MyThread2(Printer p) { this.p = p; }
 public void run() { p.printDocument(50); }
}

public class SynchronizationDemo {
 public static void main(String[] args) {
     Printer obj = new Printer(); // shared object
     MyThread1 t1 = new MyThread1(obj);
     MyThread2 t2 = new MyThread2(obj);
     t1.start();
     t2.start();
 }
}

//output
//
//3
//6
//9
//12
//15
//50
//100
//150
//200
//250

