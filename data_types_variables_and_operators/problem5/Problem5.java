// Read a person's age and print "Adult" or "Minor" using ternary operator
import java.util.Scanner;

public class Problem5 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a age: ");
        int age = s.nextInt();
        System.out.println((age < 18) ? "Minor" : "Adult");
    }
}
