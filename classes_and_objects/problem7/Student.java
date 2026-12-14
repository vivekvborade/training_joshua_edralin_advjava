// Create a Student class with two constructors and a method that prints details

public class Student {
    private String name;
    private static int nextId = 1;
    private int marks;
    private final int id;

    public Student(String name) {
        this(name, 0);
    }

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
        this.id = nextId++;
    }

    public void print() {
        System.out.println("Student's name: " + this.name);
        System.out.println("Student's ID: " + this.id);
        System.out.println("Student's marks: " + this.marks + "\n");

    }

    public static void main(String[] args) {
        Student s1 = new Student("Josh", 90);
        Student s2 = new Student("Bobby");
        s1.print();
        s2.print();
    }
}
