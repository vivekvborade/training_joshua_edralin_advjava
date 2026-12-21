package multithreading_basics.problem1;

// Create two threads that print numbers 1–5 with a 500 ms delay.
public class PrintNumbers implements Runnable {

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
        Thread t1 = new Thread(new PrintNumbers());
        Thread t2 = new Thread(new PrintNumbers());

        t1.start();
        t2.start();
    }
}
