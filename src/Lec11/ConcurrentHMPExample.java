package Lec11;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHMPExample {
    public static void main(String[] args) {
        ConcurrentHashMap<Integer, Integer> cph = new ConcurrentHashMap<Integer, Integer>();

        Thread t1 = new Thread(() -> {
            cph.put(101, 5000);
            System.out.println("T1 added salary for employee 101");
        });

        Thread t2 = new Thread(() -> {
            cph.put(105, 8000);
            System.out.println("T1 added salary for employee 105");
        });

        Thread t3 = new Thread(() -> {
            System.out.println(cph.get(101));
            System.out.println("T3 retrieved salary for employee 101");
        });

        t1.start();
        t2.start();
        t3.start();
    }
}
