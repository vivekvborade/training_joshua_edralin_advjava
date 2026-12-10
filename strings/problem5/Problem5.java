// Check whether 2 strings are anagrams
import java.util.Arrays;
import java.util.Scanner; 

public class Problem5 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the first word: ");
        String firstWord = s.next();
        System.out.println("Enter the second word: ");
        String secondWord = s.next();

        char[] firstWordArray = firstWord.toCharArray();
        char[] secondWordArray = secondWord.toCharArray();

        Arrays.sort(firstWordArray);
        Arrays.sort(secondWordArray);

        if (Arrays.equals(firstWordArray, secondWordArray)) {
            System.out.println("They are anagrams");
        } else {
            System.out.println("They are not anagrams");
        }
    }
}
