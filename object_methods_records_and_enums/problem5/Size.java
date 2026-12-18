package object_methods_records_and_enums.problem5;

// Create an enum Size (SMALL, MEDIUM, LARGE) with a price for each.
public enum Size {
    SMALL(10), MEDIUM(20), LARGE(30);

    private final int price;

    Size(int price) {
        this.price = price;
    }

    public int getPrice() {
        return this.price;
    }

    public static void main(String[] args) {
        System.out.println("MEDIUM (expect 20): " + Size.MEDIUM.getPrice());
    }
}
