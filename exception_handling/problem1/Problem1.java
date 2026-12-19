package exception_handling.problem1;

import java.util.Scanner;

// Divide two numbers entered by the user and handle ArithmeticException.
public class Problem1 {
    public double divide(double d1, double d2) {
        if (d2 == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return d1 / d2;
    }
}

class Main {
    public static void main(String[] args) {
        Problem1 p1 = new Problem1();

        Scanner s = new Scanner(System.in);
        System.out.println("Enter the first number");
        double d1 = s.nextDouble();
        System.out.println("Enter the second number");
        double d2 = s.nextDouble();

        try {
            System.out.println(p1.divide(d1, d2));
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
    }
}
