package collections_set_and_map.problem2;

import java.util.ArrayList;

// Find common elements between two lists using retainAll.
public class CommonElements {
    public static void main(String[] args) {
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            list1.add(i);
            list2.add(i + 3);
        }

        System.out.println("list 1: " + list1);
        System.out.println("list 2: " + list2);

        list1.retainAll(list2);
        System.out.println("list 1 after retaining common elements compared to list 2: " + list1);

    }
}
