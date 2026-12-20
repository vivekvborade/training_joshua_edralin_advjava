import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/*Write a program to read a text file and calculate:
Total number of characters.
Total number of words.
Total number of lines.
*/

public class ProgrammingAssessment1 {
    public static void main(String[] args) {
        try {
            List<String> lines = Files.readAllLines(Path.of("TextFile.txt"));
            int chars = 0;
            int words = 0;

            for (String line: lines) {
                chars += line.length();
                if (!line.isBlank()) {
                    words += line.strip().split("\\s+").length;
                }
            }

            System.out.println("Characters: " + chars);
            System.out.println("Words: " + words);
            System.out.println("Lines: " + lines.size());

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
