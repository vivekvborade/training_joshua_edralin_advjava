package stream_api_and_date_time.problem2;

import java.util.ArrayList;
import java.util.List;

// Convert a list of names to uppercase using map.
public class ConvertUppercase {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.add("Josh");
        list.add("Bob");
        list.add("Alice");

        System.out.println("Before converting: " + list);

        List<String> newList = list.stream().map(String::toUpperCase).toList();
        System.out.println("After converting: " + newList);
    }
}
