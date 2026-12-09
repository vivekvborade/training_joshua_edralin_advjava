//Count how many even and odd numbers are in an array

public class Problem4 {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int countOdd = 0;
        int countEven = 0;

        for (int n: array) {
            if (n % 2 == 0) {
                countEven++;
            } else {
                countOdd++;
            }
        }

        System.out.println("Even number count: " + countEven);
        System.out.println("Odd number count " + countOdd);
    }
}
