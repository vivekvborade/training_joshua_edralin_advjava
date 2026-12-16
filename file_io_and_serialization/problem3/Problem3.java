// Copy one file to another using Files.copy

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

// Copy one file to another using Files.copy

public class Problem3 {
    public static void main(String[] args) {
        Path source = Path.of("text.txt");
        Path destination = Path.of("copyOfText.txt");

        try {
            Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("File copied successfuly");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
