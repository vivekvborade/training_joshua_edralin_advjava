package multithreading_basics.problem4;

// Increment a shared counter from two threads 1,000 times each, then fix the wrong result with synchronized.
public class SharedCounter implements Runnable{
    private static int counter;
    private static final Object LOCK = new Object();

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            synchronized (LOCK) {
                counter++;
            }
        }
    }

    public static int getCount() {
        return counter;
    }
    
}

class Main {
    public static void main(String[] args) {
        Thread t1 = new Thread(new SharedCounter());
        Thread t2 = new Thread(new SharedCounter());

        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Counter is " + SharedCounter.getCount());
    }
}
