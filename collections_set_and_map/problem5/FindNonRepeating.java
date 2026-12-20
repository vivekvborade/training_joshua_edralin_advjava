package collections_set_and_map.problem5;

import java.util.LinkedHashMap;
import java.util.Map;

// Find the first non-repeating character in a string using a LinkedHashMap.
public class FindNonRepeating {
    public static void main(String[] args) {
        String word = "aabbccdee";
        Map<Character, Integer> charMap = new LinkedHashMap<>();

        for (char c: word.toCharArray()) {
            if (charMap.containsKey(c)) {
                int newValue = charMap.get(c) + 1;
                charMap.replace(c, newValue);
            } else {
                charMap.put(c, 1);
            }
        }

        System.out.println("Word is: " + word);

        for (var e : charMap.entrySet()) {
            if (e.getValue() == 1) {
                System.out.println("The first non-repeating char is: " + e.getKey());
                return;
            }
        }
    }
}
