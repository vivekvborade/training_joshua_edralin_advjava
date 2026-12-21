package multithreading_basics.problem2;

// Create a thread using a lambda Runnable.
public class LambdaRunnable {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> System.out.println("Hello from t1"));
        t1.start();
    }
}
