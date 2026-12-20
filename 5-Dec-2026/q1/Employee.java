public class Employee extends Person{
    public int employeeID;
    public double salary;

    Employee(String name, int age, int employeeID, double salary) {
        super(name, age);
        this.employeeID = employeeID;
        this.salary = salary;
    }
}
