import java.util.Scanner;

public class Problem2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a temperature in Celcius: ");
        int temp = scanner.nextInt();
        System.out.println(temp + " in fahrenheit: " + (temp * ((double)9/5) + 32));
    }
}
