public class Task2 implements Runnable {
    public void print() {
        System.out.println("Task2 " + Thread.currentThread().getName());
    }

    @Override
    public void run() {
        print();
    }
}
