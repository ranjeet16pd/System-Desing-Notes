public class Task3 implements Runnable {
    public void print() {
        System.out.println("Task3 " + Thread.currentThread().getName());
    }

    @Override
    public void run() {
        print();
    }
}
