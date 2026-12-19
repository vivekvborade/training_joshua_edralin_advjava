package wrappers_and_nested_classes.problem3;

// Create an outer class Car with an inner class Engine.
public class Car {
    private String make;
    private String model;
    private int speed;

    public Car(String make, String model) {
        this.make = make;
        this.model = model;
    }

    class Engine {
        private int rpm;
        void start() {
            this.rpm = 800;
            Car.this.speed = 5;
        }
    }

    public static void main(String[] args) {
        Car car = new Car("Honda", "Civic");
        Car.Engine engine = car.new Engine();
        engine.start();
    }
}
