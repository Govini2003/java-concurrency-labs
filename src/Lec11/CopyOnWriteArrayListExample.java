package Lec11;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArrayListExample {
    public static void main(String[] args) {
        CopyOnWriteArrayList<Integer> copyOnWriteArrayList = new CopyOnWriteArrayList<Integer>();
        copyOnWriteArrayList.add(10);
        copyOnWriteArrayList.add(20);
        copyOnWriteArrayList.add(30);
        // We have created the array with 3 elements
        // [10,20,30]

        Thread t1 = new Thread(() -> {
            copyOnWriteArrayList.add(40);
            System.out.println("T1 added 40");
        });

        Thread t2 = new Thread(() -> {
            copyOnWriteArrayList.remove(0);
            System.out.println("T2 removed 10");
        });

        Thread t3 = new Thread(() -> {
            for (int val: copyOnWriteArrayList) {
                System.out.println("T3 reading " + val);
            }
        });

        t1.start();
        t2.start();
        t3.start();
    }
}
