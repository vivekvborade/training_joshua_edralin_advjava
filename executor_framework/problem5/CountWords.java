package executor_framework.problem5;

// Count words from 3 strings in parallel into a ConcurrentHashMap.

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CountWords {
    public static void main(String[] args) {
        ConcurrentHashMap<String, Integer> counts = new ConcurrentHashMap<>();

        List<String> texts = List.of("a a b c", "b b c c", "c c c c");
        try (ExecutorService pool = Executors.newFixedThreadPool(3)) {
            for (String t : texts) {
                pool.submit(() -> {
                    for (String w : t.split(" ")) {
                        counts.merge(w, 1, Integer::sum);
                    }
                });
            }
        }
        System.out.println(counts);
    }
}
