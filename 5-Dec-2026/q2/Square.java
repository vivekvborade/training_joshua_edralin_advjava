public class Square extends Shape {
    double length;
    
    Square(double length) {
        this.length = length;
    }

    @Override 
    public double calculateArea() {
        return this.length * this.length;
    }
}
