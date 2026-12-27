public class MutliThreading {
    public static void main(String[] args) {

        Thread t1=new Thread(new Task1());
        Thread t2=new Thread(new Task2());
        Thread t3=new Thread(new Task3());

        t1.start();
        t2.start();
        t3.start();


    }
}
