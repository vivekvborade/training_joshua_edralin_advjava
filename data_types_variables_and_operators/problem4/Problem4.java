
import java.util.Scanner;

//Swap 2 numbers without using a third variable 
public class Problem4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter first number x: ");
        int x = s.nextInt();
        System.out.println("Enter second number y: ");
        int y = s.nextInt();

        x = x + y;
        y = x - y;
        x = x - y;

        System.out.println("After swap, x: " + x + " y: " + y);
    }
}
