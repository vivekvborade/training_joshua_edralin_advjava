package stream_api_and_date_time.problem4;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Group a list of words by their length using groupingBy.
public class GroupByLength {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("a");
        list.add("b");
        list.add("to");
        list.add("by");
        list.add("two");
        list.add("bye");
        
        Map<Integer, List<String>> wordsByLength = list.stream()
                                                .collect(Collectors.groupingBy(String::length));
        
        System.out.println(wordsByLength);
    }
}
