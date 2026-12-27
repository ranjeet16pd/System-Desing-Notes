package ThreadState;

public class State {
    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        System.out.println(t1.getState());
        t1.start();
        ;
        System.out.println(t1.getState());


    }
}
