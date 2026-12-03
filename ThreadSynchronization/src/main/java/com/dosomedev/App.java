package com.dosomedev;
// Follow for more - https://dev.to/krishna7852/50-interview-questions-on-multithreading-with-answers-2f8n

import java.util.Scanner;

public class App {
    // Please follow the link for process synchronization
    // https://www.geeksforgeeks.org/java/synchronization-in-java/


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("[1] to run method Synchronization");
        System.out.println("[2] to run block Synchronization");
        System.out.print("Enter a number: ");
        int choice = scanner.nextInt();
        scanner.close();

        SynchronizedCounter synchronizedCounter = null;
        switch (choice) {
            case 1:
                synchronizedCounter = new MethodSynchronizedCounter();
                break;
            case 2:
                synchronizedCounter = new BlockSynchronizedCounter();
                break;
            default:
                System.out.println("Number not implemented.");
                break;
        }
        final SynchronizedCounter counter = synchronizedCounter;

        Thread t1 = new Thread(()-> {
            for (int i=0; i<10000; i++) {
                counter.increment();
            }
        });

        Thread t2 = new Thread(()-> {
            for (int i=0; i < 10000; i++) {
                counter.increment();
            }
        });

        t1.start(); t2.start();

        try {
            t1.join();
            t2.join();
        } catch (Exception e) {

        }
        System.out.println("Total Count " + counter.get());
    }
}
