package sorting_queues_generics.problem5;

// Create a generic class Pair<K, V> and use it with two different types.
public class Pair<K, V> {
    private final K key;
    private final V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return this.key;
    }

    public V getValue() {
        return this.value;
    }
}

class Main {
    public static void main(String[] args) {
        Pair<String, Integer> p1 = new Pair<>("Hi", 123);
        System.out.println("key: " + p1.getKey() + ", value: " + p1.getValue());
        Pair<Double, Character> p2 = new Pair<>(5.0, 'a');
        System.out.println("key: " + p2.getKey() + ", value: " + p2.getValue());

    }
}
