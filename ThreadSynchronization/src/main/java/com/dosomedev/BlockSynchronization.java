package com.dosomedev;

public class BlockSynchronization {
    private int c = 0;

    public void inc() {

        // Synchronize only this block
        synchronized (this) { c++; }
    }

    public int get() { return c; }

    public static void main(String[] args) {

        BlockSynchronization cnt = new BlockSynchronization();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++)
                cnt.inc();
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++)
                cnt.inc();
        });

        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (Exception e) {
            System.out.println();
        }
        System.out.println("Counter: " + cnt.get());
    }
}
