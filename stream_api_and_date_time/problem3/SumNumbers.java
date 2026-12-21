package stream_api_and_date_time.problem3;

import java.util.ArrayList;
import java.util.List;

// Find the sum of all numbers in a list using reduce.
public class SumNumbers {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            list.add(i);
        }

        System.out.println("List of numbers: " + list);
        int sum = list.stream().reduce(0, Integer::sum);
        System.out.println("Sum of numbers: " + sum);
    }
}
