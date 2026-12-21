package executor_framework.problem2;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

// Use a Callable to return the square of a number and read it with Future.
public class FindSquare {
    public static void main(String[] args) {
        try(ExecutorService pool = Executors.newFixedThreadPool(2)) {
            Callable<Integer> square = () -> {
                Thread.sleep(500);
                return 7 * 7;
            };
            Future<Integer> f = pool.submit(square);
            System.out.println("submitted, done? " + f.isDone());
            Integer result = f.get();
            System.out.println(result);
        } catch (InterruptedException | ExecutionException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
