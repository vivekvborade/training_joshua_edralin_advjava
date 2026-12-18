package object_methods_records_and_enums.problem2;

import java.util.Objects;

// Override toString in a Book class to print its details.
public class Employee {
    String name;
    int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Employee other)) {
            return false;
        }
        return this.id == other.id;
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("Josh", 1);
        Employee e2 = new Employee("Joe", 1);
        Employee e3 = new Employee("Josh", 2);
        System.out.println(String.valueOf(e1.equals(e2)));
        System.out.println(String.valueOf(e1.equals(e3)));
    }
    

    
}
