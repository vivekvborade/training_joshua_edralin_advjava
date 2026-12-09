//Reverse an array in place

import java.util.Arrays;

public class Problem3 {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5 ,6 ,7 ,8 ,9, 10};
        System.out.println("array before reversing: " + Arrays.toString(array));
        for (int i = 0; i < (array.length / 2) - 1; i ++) {
            int temp = array[i];
            array[i] = array[array.length - 1 - i];
            array[array.length - 1 - i] = temp;
        }
        System.out.println("array after reversing: " + Arrays.toString(array));
    }
}
