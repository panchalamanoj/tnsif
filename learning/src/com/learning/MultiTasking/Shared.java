package com.learning.MultiTasking;

public class Shared {
    int data;
    boolean dataAvailable = false;

    synchronized void store(int value) {
        while (dataAvailable) {
            try { wait(); } catch (Exception e) {}
        }
        System.out.println("Stored: " + value);
        data = value;
        dataAvailable = true;
        notify();
    }

    synchronized int retrieve() {
        while (!dataAvailable) {
            try { wait(); } catch (Exception e) {}
        }
        System.out.println("Retrieved: " + data);
        dataAvailable = false;
        notify();
        return data;
    }
}