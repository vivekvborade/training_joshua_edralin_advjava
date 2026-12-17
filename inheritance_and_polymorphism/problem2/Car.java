package inheritance_and_polymorphism.problem2;

public class Car extends Vehicle {
    String model;

    Car(String make, String model, int wheels) {
        super(make, wheels);
        this.model = model;
    }

    @Override
    public String toString() {
        return "make: " + this.make + ", model: " + this.model + ", wheels: " + this.wheels;
    }

    

    public static void main(String[] args) {
        Car car = new Car("Toyota ", "Honda", 4);
        System.out.println(car);
    }
}
