package Lec11;

import java.util.concurrent.ConcurrentLinkedQueue;

public class ConcurrentLinkedQExample {
    public static void main(String[] args) {
        ConcurrentLinkedQueue<Integer> arrayBlockingQueue = new ConcurrentLinkedQueue<Integer>();

        Thread prodcuerThread = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                arrayBlockingQueue.offer(i);
                System.out.println("Producer produced " + i);
            }
        });

        Thread consumerThread = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                arrayBlockingQueue.remove();
            }
        });

        prodcuerThread.start();
        consumerThread.start();
    }
}
