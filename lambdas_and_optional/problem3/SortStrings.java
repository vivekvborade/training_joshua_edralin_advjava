package lambdas_and_optional.problem3;

import java.util.ArrayList;
import java.util.List;

// Sort a list of strings by length using a lambda.
public class SortStrings {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("zebra", "chocolate", "apple", "banana"));
        System.out.println("Before sorting: " + list);
        list.sort((a, b) -> a.length() - b.length());
        System.out.println("After sorting: " + list);
    }
}
