import java.time.*;
import java.time.temporal.ChronoUnit;

public class Main {
    static void calculate(LocalDate invoice, LocalDate today) {
        LocalDate due = invoice.plusDays(30);
        Period term = Period.between(invoice, due);
        long overdue = Math.max(0, ChronoUnit.DAYS.between(due, today));
        System.out.println("Invoice: " + invoice + " | Due: " + due);
        System.out.println("Term: " + term + " | As of: " + today);
        System.out.println("Overdue days: " + overdue + "\n");
    }
    public static void main(String[] args) {
        calculate(LocalDate.of(2026, 11, 4), LocalDate.of(2026, 12, 4));
        calculate(LocalDate.of(2026, 11, 4), LocalDate.of(2026, 12, 3));
        calculate(LocalDate.of(2026, 11, 4), LocalDate.of(2026, 12, 9));
        calculate(LocalDate.of(2024, 1, 31), LocalDate.of(2024, 3, 2));
        calculate(LocalDate.of(2026, 12, 15), LocalDate.of(2027, 1, 15));
    }
}
