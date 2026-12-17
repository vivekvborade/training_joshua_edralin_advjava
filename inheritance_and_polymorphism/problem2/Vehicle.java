//Create Vehicle -> Car and call the parent constructor with super.
package inheritance_and_polymorphism.problem2;

public class Vehicle {
    String make;
    int wheels;

    Vehicle (String make) {
        this.make = make;
    }

    Vehicle (String make, int wheels) {
        this.make = make;
        this.wheels = wheels;
    }
}
