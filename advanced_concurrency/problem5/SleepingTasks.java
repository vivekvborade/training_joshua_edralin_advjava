package advanced_concurrency.problem5;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

// Run 1,000 sleeping tasks on virtual threads and print the total time.
public class SleepingTasks {
    public static void main(String[] args) {
        Instant start = Instant.now();

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            IntStream.range(0, 1_000).forEach(i ->
                executor.submit(() -> {
                    Thread.sleep(Duration.ofSeconds(1));   // simulates a 1 s I/O call
                    return i;
                }));
        }   // close() waits for all 1,000 tasks to finish

        System.out.println(Duration.between(start, Instant.now()).toMillis() + " ms");
    }
}