package sorting_queues_generics.problem2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// Sort the same students by name using a Comparator.
public class Student{
    private String name;
    private int marks;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Name: " + this.name + ", marks: " + this.marks;
    }

    public String getName() {
        return this.name;
    }

    
}

class Main {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student("Josh", 100));
        list.add(new Student("Joe", 50));
        list.add(new Student("Alice", 80));

        System.out.println("Before sorting: " + list);

        Comparator<Student> byName = Comparator.comparing(Student::getName);
        list.sort(byName);

        System.out.println("After sorting: " + list);
    }
}
