import java.time.*;
import java.util.*;

public class Main {
    static LocalDate nextWorkingDay(LocalDate date, List<LocalDate> holidays) {
        LocalDate next = date.plusDays(1);
        while (next.getDayOfWeek() == DayOfWeek.SATURDAY ||
               next.getDayOfWeek() == DayOfWeek.SUNDAY || holidays.contains(next)) {
            next = next.plusDays(1);
        }
        return next;
    }
    public static void main(String[] args) {
        List<LocalDate> holidays = Arrays.asList(
            LocalDate.of(2026, 12, 25), LocalDate.of(2027, 1, 1));
        LocalDate[] dates = {LocalDate.of(2026, 12, 3),
            LocalDate.of(2026, 12, 4), LocalDate.of(2026, 12, 5),
            LocalDate.of(2026, 12, 24), LocalDate.of(2026, 12, 31)};
        for (LocalDate date : dates) {
            System.out.println(date + " -> " + nextWorkingDay(date, holidays));
        }
    }
}
