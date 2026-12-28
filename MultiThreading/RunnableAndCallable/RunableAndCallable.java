package RunnableAndCallable;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RunableAndCallable {


    public static void main(String[] args) {

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        executorService.submit(() -> {
            System.out.println("Hello World from Callable");
        });
        executorService.submit(() -> {
            System.out.println("Hello World from RunnableAndCallable");
        });
    }


}
