package lambdas_and_optional.problem2;

// Use a Predicate<Integer> to check if a number is even.

import java.util.function.Predicate;

// Use a Predicate<Integer> to check if a number is even.
public class EvenNumber {
    public static void main(String[] args) {
        Predicate<Integer> isEven = a -> a % 2 == 0;
        System.out.println("4 is even: " + isEven.test(4));
        System.out.println("5 is even: " + isEven.test(5));
    }
}
