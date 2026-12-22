package com.dosomedev;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ProducerConsumerNonBlocking implements ProducerConsumerQueue {

    private static final int POISON_PILL = -1;
    private final BlockingQueue<Integer> blockingQueue;
    List<Integer> MESSAGES = new ArrayList<>(Arrays.asList(1, 3, 5, 7, 9, 11, 13, 15, 17, 19));

    ProducerConsumerNonBlocking() {
        blockingQueue = new ArrayBlockingQueue<>(10);
    }

    @Override
    public void produce() throws InterruptedException {

        for (Integer message: MESSAGES) {
            while (!blockingQueue.offer(message)) {
                Thread.sleep(100);
            }
            System.out.println("Produced: " + message);
        }

        while (!blockingQueue.offer(POISON_PILL)) {
            Thread.sleep(50);
        }
    }

    @Override
    public void consume() {
        while (true) {
            Integer message = blockingQueue.poll();
            if (message == null) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
                continue;
            }
            if (message == POISON_PILL) {
                break;
            }
            System.out.println("Consumed: " + message);
        }
    }
}
