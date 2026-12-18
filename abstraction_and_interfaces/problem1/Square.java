package abstraction_and_interfaces.problem1;

public class Square extends Shape {
    private final double side;

    public Square(double side) {
        super("square");
        this.side = side;
    }

    @Override
    public double area() {
        return this.side * this.side;
    }

    @Override
    public double perimeter() {
        return this.side * 4;
    }

    

    
}
