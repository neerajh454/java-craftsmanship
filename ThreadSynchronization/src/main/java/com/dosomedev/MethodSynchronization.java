package com.dosomedev;

public class MethodSynchronization {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }

    public static void main(String[] args) {
        MethodSynchronization methodSynchronization = new MethodSynchronization();

        Thread t1 = new Thread(() -> {
            for (int i=0; i<1000; i++) {
                methodSynchronization.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i=0; i <1000; i++) {
                methodSynchronization.increment();;
            }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Counter: " + methodSynchronization.getCount());

    }
}
