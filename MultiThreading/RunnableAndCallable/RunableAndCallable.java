package RunnableAndCallable;

import java.util.Date;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class RunableAndCallable {


    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService executorService = Executors.newFixedThreadPool(1);

        long start = System.currentTimeMillis();

        for (int i = 0; i < 100; i++) {
            Future<?> future1 = executorService.submit(() -> {
                System.out.println("Hello World from Callable and returning 5 with thread : " + Thread.currentThread().getName());
                return 5;
            });

            Future<?> future2 = executorService.submit(() -> {
                System.out.println("Hello World from Callable and returning  with thread : " + Thread.currentThread().getName());
            });

            System.out.println("Future1: " + future1.get());
            System.out.println("Future2: " + future2.get());
        }
        long end = System.currentTimeMillis();

        System.out.println("Now2-Now1: " + (end - start));


    }


}
