package abstraction_and_interfaces.problem1;

// Create an abstract class Shape with abstract area(), and implement Circle and Square.
public abstract class Shape {
    private final String name;

    protected Shape(String name) {
        this.name = name;
    }

    public abstract double area();
    public abstract double perimeter();

    @Override
    public String toString() {
        return this.name + ", area = " + this.area() + ", perimeter = " + this.perimeter();
    }

    
}