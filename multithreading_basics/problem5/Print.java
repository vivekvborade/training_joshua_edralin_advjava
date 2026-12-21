package multithreading_basics.problem5;

// Print even and odd numbers alternately from two threads using wait/notify.
public class Print {
    private int next = 0;

    public synchronized void printEven(int end) throws InterruptedException{
        while (next <= end) {
            if (next % 2 != 0) {      
                wait();
                continue;             
            }
            System.out.println(Thread.currentThread().getName() + ": " + next);
            next++;
            notifyAll();
        }
    }

    public synchronized void printOdd(int end) throws InterruptedException {
        while (next <= end) {
            if (next % 2 == 0) {      
                wait();
                continue;
            }
            System.out.println(Thread.currentThread().getName() + ": " + next);
            next++;
            notifyAll();
        }
    }
}

class Main {
    public static void main(String[] args) {
        Print p = new Print();

        Thread odd = new Thread(() -> {
            try {
                p.printOdd(10);
            } catch (InterruptedException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }, "odd");

        Thread even = new Thread(() -> {
            try {
                p.printEven(10);
            } catch (InterruptedException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }, "even");

        even.start();
        odd.start();            
    } 
}
