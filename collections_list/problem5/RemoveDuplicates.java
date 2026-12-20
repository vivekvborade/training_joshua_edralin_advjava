package collections_list.problem5;

import java.util.ArrayList;
import java.util.List;

// Remove duplicate elements from a list while keeping order.
public class RemoveDuplicates {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            list.add(i);
            list.add(i);
        }
        System.out.println("List of numbers before: " + list);

        List<Integer> unique = list.stream().distinct().toList();
        System.out.println("After removing duplicates: " + unique);
    }
}
