package exception_handling.problem3;

// Handle NumberFormatException when parsing “abc” to an int.
public class Problem3 {
    public static void main(String[] args) {
        String string = "abc";

        try {
            int i = Integer.parseInt(string);
        } catch (NumberFormatException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
