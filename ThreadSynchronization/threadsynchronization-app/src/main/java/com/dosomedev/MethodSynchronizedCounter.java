package com.dosomedev;

public class MethodSynchronizedCounter implements SynchronizedCounter {

    private int counter = 0;

    @Override
    public synchronized void increment() {
        counter++;
    }

    @Override
    public int get() {
        return counter;
    }


//    public static void main(String[] args) {
//        MethodSynchronizedCounter methodSynchronization = new MethodSynchronizedCounter();
//
//        Thread t1 = new Thread(() -> {
//            for (int i=0; i<1000; i++) {
//                methodSynchronization.increment();
//            }
//        });
//
//        Thread t2 = new Thread(() -> {
//            for (int i=0; i <1000; i++) {
//                methodSynchronization.increment();;
//            }
//        });
//
//        t1.start();
//        t2.start();
//
//        try {
//            t1.join();
//            t2.join();
//        }
//        catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//
//        System.out.println("Counter: " + methodSynchronization.getCount());
//
//    }
}
