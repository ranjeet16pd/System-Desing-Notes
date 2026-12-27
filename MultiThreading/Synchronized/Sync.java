package Synchronized;

public class Sync {
    public static void main(String[] args) throws InterruptedException {

        Counter counter = new Counter();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                counter.incrementCounter();
            }
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                counter.incrementCounter();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();


        System.out.println(counter.getCounter());

    }
}
