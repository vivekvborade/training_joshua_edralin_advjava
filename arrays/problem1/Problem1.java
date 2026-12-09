
public class Problem1 {
    public static void main(String[] args) {
    int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

    int sum = 0;
    for (int n : array) {
        sum += n;
    }
    double average = (double) sum / array.length;

    System.out.println("Sum of array: " + sum);
    System.out.println("Average of array: " + average);
    }
}
