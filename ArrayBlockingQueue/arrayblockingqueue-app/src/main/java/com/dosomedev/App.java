package com.dosomedev;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        final ProducerConsumerQueue queue;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1 for ProducerConsumerBlocking queue");
        System.out.println("Enter 2 for ProducerConsumerNonBlocking queue");
        int option = sc.nextInt();
        if (option == 1) {
            queue = new ProducerConsumerBlocking();
        } else if (option == 2) {
            queue = new ProducerConsumerNonBlocking();
        } else {
            System.out.println("Invalid input. Please enter 1 or 2.");
            return;
        }

        Runnable producerTask = () -> {
            try {
                queue.produce();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Producer interrupted.");
            }
        };

        Runnable consumerTask = () -> {
            try {
                queue.consume();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Consumer interrupted.");
            }
        };

        Thread producerThread = new Thread(producerTask, "Producer-Thread");
        Thread consumerThread = new Thread(consumerTask, "Consumer-Thread");

        producerThread.start();
        consumerThread.start();

        try {
            producerThread.join();
            consumerThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Main thread interrupted while waiting for workers.");
        }

        System.out.println("Done.");

    }
}
