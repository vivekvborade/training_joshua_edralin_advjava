import java.util.Locale;

// Create a ShapeFactory that returns a Circle or Square from a string.
public class ShapeFactory {

    interface Shape {
        double area();
    }

    record Circle(double radius) implements Shape {
        public double area() {
            return Math.PI * radius * radius;
        }
    }

    record Square(double side) implements Shape {
        public double area() {
            return side * side;
        }
    }

    public static Shape create(String type, double size) {
        if (type == null) {
            throw new IllegalArgumentException("Shape type is required");
        }
        if (size <= 0) {
            throw new IllegalArgumentException("Size must be positive: " + size);
        }
        return switch (type.trim().toLowerCase(Locale.ROOT)) {
            case "circle" -> new Circle(size);
            case "square" -> new Square(size);
            default -> throw new IllegalArgumentException("Unknown shape: " + type);
        };
    }

    public static void main(String[] args) {
        Shape circle = create("circle", 2);
        Shape square = create("SQUARE", 3);

        System.out.printf("%.2f%n", circle.area()); 
        System.out.printf("%.2f%n", square.area()); 
    }
}