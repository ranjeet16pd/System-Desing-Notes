package RunnableAndCallable;

public class RunableTask implements Runnable {


    public void printSomething() {
        System.out.println("Hello World from RunnableAndCallable");
    }


    @Override
    public void run() {
        printSomething();
    }
}
