package advanced_concurrency.problem2;

import java.util.concurrent.CompletableFuture;

public class ExceptionallyHandling {
    public static void main(String[] args) {
        CompletableFuture<Integer> safe = CompletableFuture
            .supplyAsync(() -> 10)
            .thenApply(x -> x / 0)
            .thenApply(x -> x + 1)
            .exceptionally(ex -> {
                System.out.println("Recovered: " + ex.getMessage());
                return 0;
            });

        System.out.println(safe.join());
    }
}
