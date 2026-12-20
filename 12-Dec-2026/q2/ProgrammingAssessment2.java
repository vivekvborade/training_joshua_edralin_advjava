
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

/*
Append Data to an Existing File
Write a program that:
1. Reads and displays the complete file.
2. Appends two more employee records without deleting existing data.
3. Adds employee details.
 
Creates a file named employees.txt.
 */



public class ProgrammingAssessment2 {

    private static class Employee {
        private final int id;
        private final String name;

        Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }

        String toLine() {
            return this.id + ", " + this.name + "\n";
        }
    }

    private static void save(Path path, Employee employee) throws IOException {
        Files.writeString(path, employee.toLine(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public static void main(String[] args) {
        Path path = Path.of("employees.txt");
        
        try {
            if (!Files.exists(path)) {
                save(path, new Employee(101, "Alice"));
                save(path, new Employee(102, "Bob"));
            }

            System.out.println("Before: ");
            System.out.println(Files.readString(path));

            save(path, new Employee(103, "Carlos"));
            save(path, new Employee(104, "Dana"));

            System.out.println("After: ");
            System.out.println(Files.readString(path));
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
