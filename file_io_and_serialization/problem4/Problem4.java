
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

// List all .java files in a folder using Files.walk

public class Problem4 {
    public static void main(String[] args) {
        try(Stream<Path> all = Files.walk(Path.of("../../file_io_and_serialization"))) {
            List<Path> javaFiles = all
                .filter(Files::isRegularFile)
                .filter(path -> path.toString().endsWith(".java"))
                .toList();
            javaFiles.forEach(System.out::println);
        } catch (Exception e) {
        }
    }
}
