// Check whether a number is even or odd, and positive, negative or zero
import java.util.Scanner; 

public class Problem1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number to check: ");
        int num = s.nextInt();

        if (num % 2 == 0) {
            System.out.println(num + " is even");
        } else {
            System.out.println(num + " is odd");
        }

        if (num < 0) {
            System.out.println(num + " is negative");
        } else if (num > 0) {
            System.out.println(num + " is positive");
        } else {
            System.out.println(num + " is 0");
        }
    }
}
