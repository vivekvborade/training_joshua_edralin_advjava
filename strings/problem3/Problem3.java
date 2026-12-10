// Check whether a string is a palindrome, ignoring case
import java.util.Scanner;

public class Problem3 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a word: ");
        String word = s.next().toLowerCase();

        StringBuilder sb = new StringBuilder();
        sb.append(word);
        String reversed = sb.reverse().toString();

        if (word.equals(reversed)) {
            System.out.println("Is palindrome");
        } else {
            System.out.println("Not a palindrome");
        }
    }
}
