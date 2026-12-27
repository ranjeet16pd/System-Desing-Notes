package Synchronized;

public class Counter {

    int counter;

    Counter() {
        counter = 0;

    }

    synchronized void incrementCounter() {
        counter++;
    }

    int getCounter() {
        return counter;
    }

}
