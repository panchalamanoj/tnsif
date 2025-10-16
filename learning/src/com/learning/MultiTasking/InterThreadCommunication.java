//InterThreadCommunication

package com.learning.MultiTasking;



public class InterThreadCommunication {
 public static void main(String[] args) {
     Shared s = new Shared();
     new Producer(s).start();
     new Consumer(s).start();
 }
}



//output
//
//Stored: 0
//Retrieved: 0
//Stored: 1
//Retrieved: 1
//Stored: 2
//Retrieved: 2
//Stored: 3
//Retrieved: 3
//Stored: 4
//Retrieved: 4
