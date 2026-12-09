// Calculate simple interest from principal, rate and years.
import java.util.Scanner;

public class Problem3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter principal: ");
        double principal = scanner.nextDouble();
        System.out.println("Enter rate ");
        double rate = scanner.nextDouble();
        System.out.println("Enter years: ");
        int years = scanner.nextInt();

        for (int i = 0; i <= years; i++) {
            principal = principal + principal * (rate * .01);
        }

        System.out.println("Final amount: " + principal);

    }
}
