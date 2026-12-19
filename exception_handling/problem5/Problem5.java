package exception_handling.problem5;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

//Read a file using try-with-resources and handle FileNotFoundException.
public class Problem5 {
    public static void main(String[] args) {
        // Commented file variable works, other one doesnt
        // String file = "C:\\Users\\joshe\\foresight\\training_joshua_edralin_advjava\\exception_handling\\problem5\\text.txt";
        String file = "fake.txt";
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) System.out.println(line);
        } catch (FileNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
