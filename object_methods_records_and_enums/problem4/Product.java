package object_methods_records_and_enums.problem4;

// Create a record Product(String name, double price) and validate price > 0.
public record Product(String name, double price) {
    public Product {
        if (price <= 0) {
            throw new IllegalArgumentException ("price must be > 0");
        }
    }
}

class Main {
    public static void main(String[] args) {
        Product p1 = new Product("soda", 2.00);
        Product p2 = new Product("ice cream", 0);
    }
}