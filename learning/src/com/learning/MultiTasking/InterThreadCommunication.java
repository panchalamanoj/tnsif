package com.learning.MultiTasking;

public class InterThreadCommunication {
    public static void main(String[] args) {
        Shared s = new Shared();
        new Producer(s).start();
        new Consumer(s).start();
    }
}
