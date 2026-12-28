package DeadLock;

import Synchronized.Counter;

public class Deadlock {

    public static void main(String[] args) {

        // Deadlock : it is condition where two or more threads permanently blocker
        // because each thread is waiting for each other thread to release a lock


        BankStatement bankStatement1 = new BankStatement();
        BankStatement bankStatement2 = new BankStatement();

        Thread t1 = new Thread(() -> {


            synchronized (bankStatement1) {
                bankStatement1.getBalance();
                System.out.println("Thread 1");

                synchronized (bankStatement2) {
                    bankStatement2.getBalance();
                    System.out.println("Thread 2");
                }
            }


        });

        Thread t2 = new Thread(() -> {
            synchronized (bankStatement2) {
                bankStatement2.getBalance();
                System.out.println("Thread 2");
                synchronized (bankStatement1) {
                    bankStatement1.getBalance();
                    System.out.println("Thread 1");
                }
            }

        });


        t1.start();
        t2.start();


    }
}
