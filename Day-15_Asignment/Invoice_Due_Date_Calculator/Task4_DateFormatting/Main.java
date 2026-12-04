import java.time.*;
import java.time.format.*;
import java.util.Locale;

public class Main {
    static void parseDate(String input, DateTimeFormatter formatter) {
        try {
            LocalDate date = LocalDate.parse(input, formatter);
            System.out.println(input + " -> " + date);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date: " + input);
        }
    }
    public static void main(String[] args) {
        DateTimeFormatter f1 = DateTimeFormatter.ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT);
        DateTimeFormatter f2 = DateTimeFormatter.ofPattern("dd MMM uuuu", Locale.ENGLISH)
            .withResolverStyle(ResolverStyle.STRICT);
        LocalDate date = LocalDate.of(2026, 12, 4);
        System.out.println("Format 1: " + date.format(f1));
        System.out.println("Format 2: " + date.format(f2));
        parseDate("04/12/2026", f1);
        parseDate("25 Dec 2026", f2);
        parseDate("29/02/2024", f1);
        parseDate("29/02/2026", f1);
        parseDate("31 Apr 2026", f2);
    }
}
