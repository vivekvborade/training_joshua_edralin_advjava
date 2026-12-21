package advanced_concurrency.problem1;

import java.util.concurrent.CompletableFuture;

// Fetch two values with supplyAsync and add them with thenCombine.
public class FetchAndCombine {
    public static void main(String[] args) {
        CompletableFuture<Integer> price = CompletableFuture.supplyAsync(() -> 20);
        CompletableFuture<Integer> tax = CompletableFuture.supplyAsync(() -> 22);
        int total = price.thenCombine(tax, Integer::sum).join();
        System.out.println("Combined price is " + total);
    }
}
