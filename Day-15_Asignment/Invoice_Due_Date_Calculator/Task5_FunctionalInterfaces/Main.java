import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.*;

class Invoice {
    String id;
    LocalDate invoiceDate;
    LocalDate dueDate;
    Invoice(String id, LocalDate invoiceDate) {
        this.id = id;
        this.invoiceDate = invoiceDate;
        this.dueDate = invoiceDate.plusDays(30);
    }
    long overdueDays(LocalDate today) {
        return Math.max(0, ChronoUnit.DAYS.between(dueDate, today));
    }
}

public class Main {
    public static void main(String[] args) {
        // Fixed date makes the sample output repeatable.
        Supplier<LocalDate> todaySupplier = () -> LocalDate.of(2026, 12, 4);
        LocalDate today = todaySupplier.get();
        BiPredicate<Invoice, LocalDate> isOverdue = (inv, date) -> date.isAfter(inv.dueDate);
        Consumer<Invoice> display = inv -> System.out.println(inv.id + " | Due: " +
            inv.dueDate + " | Overdue days: " + inv.overdueDays(today));

        List<Invoice> invoices = Arrays.asList(
            new Invoice("INV101", LocalDate.of(2026, 10, 25)),
            new Invoice("INV102", LocalDate.of(2026, 11, 4)),
            new Invoice("INV103", LocalDate.of(2026, 10, 15)),
            new Invoice("INV104", LocalDate.of(2026, 11, 5)),
            new Invoice("INV105", LocalDate.of(2026, 10, 25)));
        List<Invoice> overdue = new ArrayList<>();
        for (Invoice inv : invoices) {
            if (isOverdue.test(inv, today)) {
                overdue.add(inv);
            }
        }
        Comparator<Invoice> order = (a, b) -> {
            int result = Long.compare(b.overdueDays(today), a.overdueDays(today));
            return result == 0 ? a.id.compareTo(b.id) : result;
        };
        overdue.sort(order);
        System.out.println("As of: " + today);
        System.out.println("Overdue invoices (highest overdue days first):");
        overdue.forEach(display);
    }
}
