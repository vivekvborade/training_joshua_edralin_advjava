
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serial;
import java.io.Serializable;

// Serialize a Student object to a file, then deserialize it and print it

public class Problem5{
    static class Student implements Serializable{
        @Serial
        private static final long serialVersionUID = 1L;

        private String name;
        private int id;

        Student(String name, int id) {
            this.name = name;
            this.id = id;
        }

        @Override
        public String toString() {
            return "name: " + name + ", id: " + id;
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student("Josh", 1);
        
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student.ser"))){
            oos.writeObject(s1);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("student.ser"))) {
            Student s2 = (Student) ois.readObject();
            System.out.println(s2);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Error " + e.getMessage());
        }
    }
}
