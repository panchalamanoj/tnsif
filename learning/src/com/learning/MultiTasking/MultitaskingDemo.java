//Multitasking means performing multiple tasks simultaneously. In Java, it can be done using:
//
//Thread-based multitasking
//
//Process-based multitasking

package com.learning.MultiTasking;

class DownloadTask extends Thread {
 public void run() {
     for (int i = 1; i <= 5; i++)
         System.out.println("Download Task - Progress: " + i);
 }
}

class UploadTask extends Thread {
 public void run() {
     for (int i = 1; i <= 5; i++)
         System.out.println("Upload Task - Progress: " + i);
 }
}

public class MultitaskingDemo {
 public static void main(String[] args) {
     DownloadTask t1 = new DownloadTask();
     UploadTask t2 = new UploadTask();
     t1.start();
     t2.start();
 }
}

//output

//Download Task - Progress: 1
//Download Task - Progress: 2
//Download Task - Progress: 3
//Download Task - Progress: 4
//Download Task - Progress: 5
//Upload Task - Progress: 1
//Upload Task - Progress: 2
//Upload Task - Progress: 3
//Upload Task - Progress: 4
//Upload Task - Progress: 5
