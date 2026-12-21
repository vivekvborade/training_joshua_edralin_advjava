import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class Pizza {

    private static final int MAX_TOPPINGS = 5;

    private final String size;
    private final boolean cheese;
    private final List<String> toppings;

    private Pizza(Builder builder) {
        this.size = builder.size;
        this.cheese = builder.cheese;
        this.toppings = List.copyOf(builder.toppings);
    }

    public static Builder builder(String size) {
        return new Builder(size);
    }

    public static class Builder {
        private final String size;
        private boolean cheese;
        private final List<String> toppings = new ArrayList<>();

        private Builder(String size) {
            this.size = Objects.requireNonNull(size, "size is required");
        }

        public Builder cheese() {
            this.cheese = true;
            return this;
        }

        public Builder topping(String topping) {
            toppings.add(Objects.requireNonNull(topping, "topping is required"));
            return this;
        }

        public Pizza build() {
            if (toppings.size() > MAX_TOPPINGS) {
                throw new IllegalStateException("Maximum toppings: " + MAX_TOPPINGS);
            }
            return new Pizza(this);
        }
    }

    @Override
    public String toString() {
        return size + " pizza, cheese=" + cheese + ", toppings=" + toppings;
    }

    public static void main(String[] args) {
        Pizza loaded = Pizza.builder("LARGE").cheese().topping("olives").topping("jalapeno").build();
        Pizza plain = Pizza.builder("SMALL").build();

        System.out.println(loaded); // LARGE pizza, cheese=true, toppings=[olives, jalapeno]
        System.out.println(plain);  // SMALL pizza, cheese=false, toppings=[]
    }
}