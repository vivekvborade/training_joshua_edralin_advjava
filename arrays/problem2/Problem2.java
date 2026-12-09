//Find largest and smallest element in an array

public class Problem2 {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int smallest = array[0];
        int largest = array[0];

        for (int n: array) {
            if (n < smallest) {
                smallest = n;
            }
            if (n > largest) {
                largest = n;
            }
        }

        System.out.println("Smallest is " + smallest);
        System.out.println("Largest is: " + largest);
    }
}