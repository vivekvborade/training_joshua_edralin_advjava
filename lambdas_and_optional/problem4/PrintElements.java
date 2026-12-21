package lambdas_and_optional.problem4;

import java.util.ArrayList;
import java.util.List;

// Print every element of a list using a method reference.
public class PrintElements {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("zebra", "chocolate", "apple", "banana"));
        list.forEach(System.out::println);
    }
}
