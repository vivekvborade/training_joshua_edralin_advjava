package collections_list.problem2;

// Remove all even numbers from a list using an Iterator.

import java.util.ArrayList;
import java.util.Iterator;

public class RemoveEven {
    public static void main(String[] args) {
        ArrayList<Integer> listOfNumbers = new ArrayList<>();
        for (int i = 1; i < 10; i++) {
            listOfNumbers.add(i);
        }

        System.out.println("Before removing evens: ");
        System.out.println(listOfNumbers);

        Iterator<Integer> it = listOfNumbers.iterator();
        while (it.hasNext()) {
            int i = it.next();
            if (i % 2 == 0) {
                it.remove();
            }
        }

        System.out.println("After removing evens: ");
        System.out.println(listOfNumbers);
        
    }
}
