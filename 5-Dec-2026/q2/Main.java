public class Main {
    public static void main(String[] args) {
        Shape shape = new Circle(5);
        System.out.println(shape.calculateArea());   

        shape = new Rectangle(4, 6);
        System.out.println(shape.calculateArea());  

        shape = new Triangle(3, 8);
        System.out.println(shape.calculateArea());   

        shape = new Square(2);
        System.out.println(shape.calculateArea());
    }
}
