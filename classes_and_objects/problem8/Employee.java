// Use a static counter to count how many objects of a class were created

public class Employee {
    private String name;
    static int counter = 0; 

    public Employee(String name) {
        this.name = name;
        counter++;
    }

    public static int getCount() {
        return counter;
    }

    public static void main(String[] args) {
        System.out.println("The number of employees: " + Employee.getCount());
        Employee e1 = new Employee("Josh");
        System.out.println("The number of employees: " + Employee.getCount());
        Employee e2 = new Employee("Bobby");
        System.out.println("The number of employees: " + Employee.getCount());
        Employee e3 = new Employee("Roel");
        System.out.println("The number of employees: " + Employee.getCount());
    }
}