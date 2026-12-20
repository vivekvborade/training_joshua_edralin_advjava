package collections_set_and_map.problem1;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

// Find unique elements from an array using a Set.
public class UniqueElements {
    public static void main(String[] args) {
        int[] intArray = new int[10];

        for (int i = 0; i < 10; i++) {
            if (i % 2 != 0) {
                intArray[i] = i - 1;
            } else {
                intArray[i] = i;
            }
        }

        System.out.println("Array before: " + Arrays.toString(intArray));

        Set<Integer> set = new HashSet<>();

        for (int i: intArray) {
            set.add(i);
        }

        System.out.println("Hash set of array: " + set);
    }
}
