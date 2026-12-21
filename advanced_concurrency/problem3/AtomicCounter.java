package advanced_concurrency.problem3;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicCounter {
    public static void main(String[] args) {
        AtomicInteger counter = new AtomicInteger();

        Runnable job = () -> {
            for (int i = 0; i < 1000; i++) {
                counter.incrementAndGet();
            }
        };

        Thread a = new Thread(job);
        Thread b = new Thread(job);

        a.start();
        b.start();
        
        try {
            a.join();
            b.join();
        } catch (InterruptedException e) {
            System.out.println("Error: " + e.getMessage());
        }


        System.out.println(counter.get());

    }
}
