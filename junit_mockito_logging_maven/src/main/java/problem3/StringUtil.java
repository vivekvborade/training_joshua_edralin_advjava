package problem3;

public class StringUtil {
    public static boolean isPalindrome(String s) {
        if (s == null) {
            return false;
        }
        String lower = s.toLowerCase();
        return new StringBuilder(lower).reverse().toString().equals(lower);
    }
}