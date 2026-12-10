// Count the words in a sentence
import java.util.Scanner;

public class Problem4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a sentence: ");
        String sentence = s.nextLine();
        String[] words = sentence.split(" ");

        int count = 0;
        for (String word: words) {
            count++;
        }

        System.out.println("There are " + count + " words in the sentence");
    }
}
