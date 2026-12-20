public class Manager extends Employee{
    String department;
    int teamSize;

    Manager(String name, int age, int employeeID, double salary, String department, int teamSize) {
        super(name, age, employeeID, salary);
        this.department = department;
        this.teamSize = teamSize;
    }

    @Override 
    public String toString() {
        return "name: " + this.name + ", age: " + this.age + ", employee ID: " + this.employeeID + ", salary: " + this.salary + ", department: " + this.department + ", team size: " + this.teamSize;
    }
}
