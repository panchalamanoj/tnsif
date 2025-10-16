//Multithreading using Runnable Interface

package com.learning.MultiTasking;


class MyRunnable implements Runnable {
 public void run() {
     for (int i = 1; i <= 3; i++)
         System.out.println("Processed by: " + Thread.currentThread().getName());
 }
}

public class RunnableExample {
 public static void main(String[] args) {
     Thread t1 = new Thread(new MyRunnable());
     Thread t2 = new Thread(new MyRunnable());
     t1.start();
     t2.start();
 }
}
 
//output
//
//Processed by: Thread-1
//Processed by: Thread-0
//Processed by: Thread-0
//Processed by: Thread-0
//Processed by: Thread-1
//Processed by: Thread-1
//
