package stream_api_and_date_time.problem5;

import java.time.LocalDate;
import java.time.Period;


// Calculate a person’s age in years from their date of birth using Period.
public class CalculateAge {
    public static void main(String[] args) {
        LocalDate dob = LocalDate.of(1992, 10, 31);
        LocalDate today = LocalDate.of(2026, 12, 20);
        Period age = Period.between(dob, today);
        System.out.println("Age is " + age.getYears());
    }
}
