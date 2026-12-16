// Count the lines, words, and characters in a text file
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Problem2 {
    public static void main(String[] args) {
        String file = "text.txt";
        int lines = 0;
        int words = 0;
        int chars = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                lines++;
                chars += line.length();
                if (!line.isBlank()) {
                    words += line.trim().split("\\s+").length;
                }
            }

            System.out.println("Line count: " + lines);
            System.out.println("Word count: " + words);
            System.out.println("Character count: " + chars);
            
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
