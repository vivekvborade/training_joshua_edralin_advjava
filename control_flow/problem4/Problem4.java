// Check whether a number is prime.
import java.util.Scanner; 

public class Problem4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter number to check if prime: ");
        int num = s.nextInt();

        boolean isPrime = num > 1;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                isPrime = false;
                break;
            }
        }

        String message = isPrime ? (num + " is prime") : (num + " is not prime");
        System.out.println(message);

    }
}
