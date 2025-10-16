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
