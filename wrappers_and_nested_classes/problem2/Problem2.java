package wrappers_and_nested_classes.problem2;

// Compare two Integer objects holding 127 and 128 using == and explain the result.
public class Problem2 {
    public static void main(String[] args) {
        Integer i1 = 127;
        Integer i2 = 128;
        System.out.println("Result is: " + String.valueOf(i1 == i2));
    }
}

// == on Integer objects compares references, not values.
// Autoboxing uses Integer.valueOf, which caches Integer objects for -128 to 127.
// Two Integers with the same value in that range are the same cached object,
// so == is true. Outside that range (like 128), each boxing creates a new
// object, so two Integers with the same value can still be == false.
// i1 (127) vs i2 (128) is false because the values differ.
// Use equals() to compare Integer values.