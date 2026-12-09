// Print the multiplication table of any number up to 10 
import java.util.Scanner;

public class Problem3 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number 1 - 10: ");
        int num = s.nextInt();
        
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " * " + i + " = " + (num * i));
        }
    }
}
