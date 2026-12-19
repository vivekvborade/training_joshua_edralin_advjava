package wrappers_and_nested_classes.problem1;

// Convert a string "123" to an int and back to a string.
public class Problem1 {
    public static void main(String[] args) {
        String s = "123";
        System.out.println("String: " + s);
        int i = Integer.parseInt(s);
        System.out.println("Integer: " + i);
        s = String.valueOf(i);
        System.out.println("String again: " + s);
    }
}
