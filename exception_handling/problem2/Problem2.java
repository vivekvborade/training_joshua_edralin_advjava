package exception_handling.problem2;

import java.util.Scanner;

// Handle ArrayIndexOutOfBoundsException when accessing an invalid index.
public class Problem2 {
    public static void main(String[] args) {
        int[] array = {1, 2, 3};

        Scanner s = new Scanner(System.in);
        System.out.println("Enter the index where you want to start printing the array");
        int start = s.nextInt();
        System.out.println("Enter the index where you want to stop");
        int end = s.nextInt();

        try {
            for (int i = start; i <= end; i++) {
                System.out.println(array[i]);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
