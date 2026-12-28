package RunnableAndCallable;

import javax.security.auth.callback.Callback;
import java.util.concurrent.Callable;

public class CallAbleTask implements Callable {


    public void printSomething() {
        System.out.println("Hello World from Callable");
    }


    @Override
    public Object call() throws Exception {
        printSomething();
        return 8;
    }
}
