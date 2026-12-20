package collections_set_and_map.problem4;

import java.util.TreeMap;

// Store country → capital in a TreeMap and print it in sorted order.
public class PrintSorted {
    public static void main(String[] args) {
        TreeMap<String, String> treemap = new TreeMap<>();
        treemap.put("United States", "Washington D.C.");
        treemap.put("Canada", "Ottawa");
        treemap.put("Brazil", "Brasilia");
        treemap.put("United Kingdom", "London");

        System.out.println(treemap);
    }
}
