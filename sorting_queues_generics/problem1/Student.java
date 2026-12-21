package sorting_queues_generics.problem1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Sort Student objects by marks using Comparable.
public class Student implements Comparable<Student>{
    private String name;
    private int marks;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Student o) {
        return Integer.compare(this.marks, o.marks);
    }

    @Override
    public String toString() {
        return "Name: " + this.name + ", marks: " + this.marks;
    }

    
}

class Main {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student("Josh", 100));
        list.add(new Student("Joe", 50));
        list.add(new Student("Alice", 80));

        System.out.println("Before sorting: " + list);
        Collections.sort(list);
        System.out.println("After sorting: " + list);
    }
}
