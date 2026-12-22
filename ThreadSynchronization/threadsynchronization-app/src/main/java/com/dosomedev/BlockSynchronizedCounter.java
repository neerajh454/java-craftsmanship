package com.dosomedev;

// follow for more https://dev.to/krishna7852/50-interview-questions-on-multithreading-with-answers-2f8n
public class BlockSynchronizedCounter implements SynchronizedCounter {
    private int count = 0;

    @Override
    public void increment() {
        synchronized (this) { count++; }
    }

    @Override
    public int get() { return count; }

}
