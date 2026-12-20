package collections_set_and_map.problem3;

import java.util.HashMap;

// Count the frequency of each character in a string using a HashMap.
public class FrequencyOfChar {
    public static void main(String[] args) {
        String word = "elephant";
        
        HashMap<Character, Integer> charMap = new HashMap<>();

        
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
            System.out.println(e.getKey() + ": " + e.getValue());
        }
    }
}
