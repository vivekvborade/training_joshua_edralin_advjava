//Read 2 numbers and print their sum, difference, product, quotient, and remainder
import java.util.Scanner;

public class Problem1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter first number");
        int firstNum = scanner.nextInt();
        System.out.println("Enter second number");
        int secondNum = scanner.nextInt();

        System.out.println("Sum: " + (firstNum + secondNum));
        System.out.println("Difference: " + (firstNum - secondNum));
        System.out.println("Product: " + (firstNum * secondNum));
        System.out.println("Quotient: " + ((double) firstNum / secondNum));
        System.out.println("Remainder: " + (firstNum % secondNum));

    }
}
