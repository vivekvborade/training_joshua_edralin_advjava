// Write 5 lines of text to a file and read them back

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;


public class Problem1 {
    public static void main(String[] args) {
        String file = "text.txt";

        try(BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write("first line" + "\n");
            bw.write("second line" + "\n");
            bw.write("third line" + "\n");
            bw.write("fourth line"+ "\n");
            bw.write("fifth line");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try(BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found" + e.getMessage());
        } catch (IOException e) {
            System.out.println("Read failed: " + e.getMessage());
        }

    }
}
