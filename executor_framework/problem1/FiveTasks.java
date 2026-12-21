package executor_framework.problem1;

// Submit 5 tasks to a fixed thread pool of size 2 and print which thread runs each.

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FiveTasks {
    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(2);
        for (int i = 0; i < 5; i++) {
            int id = i;
            pool.submit(() -> System.out.println("Task " + id + " on " + Thread.currentThread().getName()));
        }
        pool.shutdown();
    }


}
