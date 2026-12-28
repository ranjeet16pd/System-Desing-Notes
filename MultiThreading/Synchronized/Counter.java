package Synchronized;

public class Counter {

    int counter;

    public Counter() {
        counter = 0;

    }

    synchronized void incrementCounter() {
        counter++;
    }

    int getCounter() {
        return counter;
    }

}
