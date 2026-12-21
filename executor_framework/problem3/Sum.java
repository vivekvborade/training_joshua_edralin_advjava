package executor_framework.problem3;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.IntStream;

public class Sum {
    public static void main(String[] args) {
        try (ExecutorService pool = Executors.newFixedThreadPool(4)) {
            List<Callable<Integer>> tasks = new ArrayList<>();
            for (int part = 0; part < 4; part++) {
                int from = part * 25 + 1;
                int to = from + 24;
                tasks.add(() -> IntStream.rangeClosed(from, to).sum());
            }
            List<Future<Integer>> futures = pool.invokeAll(tasks);
            int total = 0;
            for (Future<Integer> f : futures) total += f.get();
            System.out.println(total);
        } catch (InterruptedException | ExecutionException e ) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
