package sorting_queues_generics.problem3;



import java.util.PriorityQueue;

// Use a PriorityQueue to print numbers from smallest to largest.
public class PQueue {
    public static void main(String[] args) {
        PriorityQueue<Integer> pqueue = new PriorityQueue<>();
        int[] arr = {4, 3, 5, 2, 1};
        for (int i: arr) {
            pqueue.offer(i);
        }

        System.out.println("Priority queue: " + pqueue);
        System.out.println("Printing from smallest to largest:");
        while (!pqueue.isEmpty()) {
            System.out.print(pqueue.poll() + " ");
        }
    }
    
}
