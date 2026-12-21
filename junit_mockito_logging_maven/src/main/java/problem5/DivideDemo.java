package problem5;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DivideDemo {
    private static final Logger log = LoggerFactory.getLogger(DivideDemo.class);

    public static double divide(double d1, double d2) {
        if (d2 == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return d1 / d2;
    }

    public static void main(String[] args) {
        double a = 5;
        double b = 0;

        log.debug("Dividing {} by {}", a, b);
        try {
            double result = divide(a, b);
            log.info("Result: {}", result);
        } catch (ArithmeticException e) {
            log.error("Division failed for {} / {}", a, b, e);
        }
    }
}