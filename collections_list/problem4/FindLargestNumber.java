package collections_list.problem4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

// Find the largest number in a list using Collections.max.
public class FindLargestNumber {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        Random rand = new Random();
        for (int i = 0; i < 10; i++) {
            list.add(rand.nextInt(20));
        }

        System.out.println("List of numbers: " + list);
        int largest = Collections.max(list);

        System.out.println("Largest number is: " + largest);
    }
}
