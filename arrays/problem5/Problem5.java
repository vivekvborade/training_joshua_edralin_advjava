
import java.util.Arrays;

// Add two 3 x 3 matrices and print the result 

public class Problem5 {
    public static void main(String[] args) {
        int[][] matrix1 = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int[][] matrix2 = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int[][] newMatrix = new int[3][3];

        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix1[i].length; j++) {
                newMatrix[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }

        System.out.println("New 3 x 3 Matrix:");
        System.out.println(Arrays.deepToString(newMatrix));
    }
}

