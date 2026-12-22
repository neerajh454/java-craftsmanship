package com.dosomedev;

public interface ProducerConsumerQueue {
    void produce() throws InterruptedException;
    void consume() throws InterruptedException;
}
