package problem1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {
    private Calculator calc;

    @BeforeEach
    void setUp() {
        calc = new Calculator();
    }

    @Test
    @DisplayName("2 + 3 = 5")
    void addsTwoNumbers() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("-3 + -7 = -10")
    void addWithNegatives() {
        assertEquals(-10, calc.add(-3, -7));
    }

    @Test
    @DisplayName("0 + -7 = -7")
    void addWithZero() {
        assertEquals(-7, calc.add(0, -7));
    }

    @Test
    @DisplayName("5 - 3 = 2")
    void subtractsTwoNumbers() {
        assertEquals(2, calc.subtract(5, 3));
    }

    @Test
    @DisplayName("2 - 7 = -5")
    void subtractCanGoNegative() {
        assertEquals(-5, calc.subtract(2, 7));
    }

    @Test
    @DisplayName("8 / 4 = 2")
    void divideTwoNumbers() {
        assertEquals(2, calc.divide(8, 4));
    }

    @Test
    @DisplayName("7 / 2 = 3")
    void divideIntegers() {
        assertEquals(3, calc.divide(7, 2));
    }
}