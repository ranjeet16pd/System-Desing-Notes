package RunnableAndCallable;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RunableAndCallable {


    public static void main(String[] args) {
        RunableTask runableTask = new RunableTask();
        CallAbleTask callAbleTask = new CallAbleTask();
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        executorService.submit(runableTask);
         executorService.submit(callAbleTask);
    }


}
