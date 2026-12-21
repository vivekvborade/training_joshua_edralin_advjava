package multithreading_basics.problem3;

// Use join() so the main thread waits for a worker thread to finish.
public class ThreadJoin implements Runnable{
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}

class Main {
    public static void main(String[] args) {
        Thread t1 = new Thread(new ThreadJoin());
        Thread t2 = new Thread(new ThreadJoin());

        t1.start();
        t2.start();
        try {
            System.out.println("Before join");
            t1.join();  
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("All done");
        
    }

}