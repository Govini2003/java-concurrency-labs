package Lec11;

import java.util.concurrent.ArrayBlockingQueue;

public class Buffer {
    public static void main(String[] args) {
        ArrayBlockingQueue<Integer> arrayBlockingQueue = new ArrayBlockingQueue<Integer>(3);

        Thread prodcuerThread = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                arrayBlockingQueue.add(i);
                System.out.println("Producer produced " + i);
            }
        });

        Thread consumerThread = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                arrayBlockingQueue.poll();
            }
        });

        prodcuerThread.start();
        consumerThread.start();
    }
}