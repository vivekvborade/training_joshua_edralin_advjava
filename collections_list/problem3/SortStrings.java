package collections_list.problem3;

import java.util.ArrayList;
import java.util.Collections;

// Sort a list of strings alphabetically and in reverse.
public class SortStrings {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("apple");
        list.add("can");
        list.add("horse");
        list.add("garbage");
        list.add("chat");

        System.out.println("List before sort: " + list);

        Collections.sort(list);
        System.out.println("List after sorting alphabetically" + list);

        Collections.reverse(list);
        System.out.println("List after reversing: " + list);
    }
    
}
