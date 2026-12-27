package OddEven;

public class Problem1 {
    public static void main(String[] args) throws InterruptedException {
        // print the number from 1 to 30 in order
        //Odd numbers and Even Numbers is printed in two different threads


        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 29; i += 2) {
                System.out.println(i);
                try {
                    Thread.sleep(3000);
                } catch (Exception e) {

                }

            }
        });


        Thread t2 = new Thread(() -> {
            for (int i = 2; i <= 30; i += 2) {
                System.out.println(i);
                try {
                    Thread.sleep(3000);
                } catch (Exception e) {

                }

            }
        });


        t1.start();

        Thread.sleep(2000);
        t2.start();
    }
}
