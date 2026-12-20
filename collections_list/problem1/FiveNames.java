package collections_list.problem1;

import java.util.ArrayList;

// Store 5 names in an ArrayList and print them.
public class FiveNames {
    public static void main(String[] args) {
        ArrayList<String> listOfNames = new ArrayList<>();
        listOfNames.add("Josh");
        listOfNames.add("Alice");
        listOfNames.add("Bob");
        listOfNames.add("Frank");
        listOfNames.add("James");

        for (String name : listOfNames) {
            System.out.println(name);
        }
    }
}
