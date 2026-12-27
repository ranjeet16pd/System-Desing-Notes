public class MutliThreading {
    public static void main(String[] args) throws InterruptedException {

        Thread.sleep(2000);

       System.out.println( Thread.currentThread().getName());

        Thread t1=new Thread(()->{
            System.out.println("Thread1 " + Thread.currentThread().getName());
        });
        Thread t2=new Thread(new Task2());
        Thread t3=new Thread(new Task3());

        t1.start();
        t2.start();
        t3.start();


    }
}
