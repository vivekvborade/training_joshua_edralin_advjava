package wrappers_and_nested_classes.problem4;

// Create an anonymous class that implements Runnable and prints a message.
public class Problem4 {
    public static void main(String[] args) {
        Runnable task = new Runnable() {
            @Override
            public void run() {
                System.out.println("This is running");
            }
        };
        
        new Thread(task).start();
    }
}
