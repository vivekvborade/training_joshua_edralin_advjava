// count vowels and consonants in a string
import java.util.Scanner; 

public class Problem1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a word: ");
        String word = s.next();

        int vowelCount = 0;
        int consonantCount = 0;
        char[] vowelSet = {'a', 'e', 'i', 'o', 'u'};


        for (int i = 0; i < word.length(); i++) {
            boolean charFound = false;
            for (char c : vowelSet) {
                if (word.charAt(i) == c) {
                    vowelCount++;
                    charFound = true;
                }
            }
            if (charFound == false) {
                consonantCount++;
        }
        }

        System.out.println("Vowels count: " + vowelCount + ", consonant count: " + consonantCount);

    }
}
