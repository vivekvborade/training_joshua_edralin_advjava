package stream_api_and_date_time.problem1;

import java.util.ArrayList;
import java.util.List;

// From a list of numbers, print only the even numbers using a stream.
public class PrintEven {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i < 11; i++) {
            list.add(i);
        }
        list.stream().filter(n -> n % 2 == 0).forEach(n -> System.out.print(n + " "));
    }
}
