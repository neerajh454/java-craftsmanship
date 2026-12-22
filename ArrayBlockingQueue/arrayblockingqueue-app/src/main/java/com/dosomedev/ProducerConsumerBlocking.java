package com.dosomedev;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ProducerConsumerBlocking implements ProducerConsumerQueue {

    private final BlockingQueue<Integer> blockingQueue;
    private static final int POISON_PILL = -1;
    private final List<Integer> MESSAGES = Arrays.asList(1, 3, 5, 7, 9, 11, 13, 15, 17, 19);

    ProducerConsumerBlocking() {
        blockingQueue = new ArrayBlockingQueue<>(10);
    }

    @Override
    public void produce() throws InterruptedException {

        try {
            for (Integer message : MESSAGES) {
                blockingQueue.put(message);
                System.out.println("produced (blocking): " + message);
                Thread.sleep(100);
            }
            blockingQueue.put(POISON_PILL);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw e;
        }
    }

    @Override
    public void consume() throws InterruptedException {
        while (true) {
            int message = blockingQueue.take();
            if (message == POISON_PILL) {
                break;
            }
            System.out.println("Consumed (blocking): " + message);
        }
    }
}
