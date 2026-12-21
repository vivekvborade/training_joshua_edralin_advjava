package lambdas_and_optional.problem5;

import java.util.List;
import java.util.Optional;

// Return an Optional<String> from a search method and print “Not found” when empty.
public class Search {
    static Optional<String> findByPrefix(List<String> items, String prefix) {
        for (String s: items) {
            if (s.startsWith(prefix)) {
                return Optional.of(s);
            }
        }
        return Optional.empty();
    }
}

class Main {
    public static void main(String[] args) {
        List<String> cities = List.of("San Diego", "Redding", "Detroit", "Minnesota");
        Search.findByPrefix(cities, "Sa").ifPresentOrElse(
            c -> System.out.println("Found: " + c), 
            () -> System.out.println("Not found"));
        System.out.println(Search.findByPrefix(cities, "ab").orElse("Not Found"));
        System.out.println(Search.findByPrefix(cities, "Mi").orElse("Not Found"));
    }
}
