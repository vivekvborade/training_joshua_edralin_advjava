/*
Create two threads:
Both threads should execute concurrently.
Thread 2 prints numbers from 6 to 10.
Thread 1 prints numbers from 1 to 5. */

public class Threads {

    private static class NumberPrinter implements Runnable {
        private final String label;
        private final int start;
        private final int end;

        NumberPrinter(String label, int start, int end) {
            this.label = label;
            this.start = start;
            this.end = end;
        }

        @Override
        public void run() {
            for (int i = start; i <= end; i++) {
                System.out.println(label + ": " + i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    public static void main(String[] args) {
        Thread first = new Thread(new NumberPrinter("Thread 1", 1, 5));
        Thread second = new Thread(new NumberPrinter("Thread 2", 6, 10));

        first.start();
        second.start();
    }
}