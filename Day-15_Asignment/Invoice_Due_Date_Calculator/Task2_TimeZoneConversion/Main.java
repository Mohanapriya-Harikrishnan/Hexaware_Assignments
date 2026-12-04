import java.time.*;

public class Main {
    static void convert(String timestamp) {
        Instant instant = Instant.parse(timestamp);
        ZonedDateTime utc = instant.atZone(ZoneId.of("UTC"));
        ZonedDateTime india = utc.withZoneSameInstant(ZoneId.of("Asia/Kolkata"));
        ZonedDateTime newYork = utc.withZoneSameInstant(ZoneId.of("America/New_York"));
        System.out.println("UTC: " + utc);
        System.out.println("India: " + india);
        System.out.println("New York: " + newYork);
        System.out.println("Local date and time in India: " + india.toLocalDateTime());
        System.out.println("Back to UTC: " + newYork.toInstant());
        System.out.println("Same instant: " + india.toInstant().equals(newYork.toInstant()) + "\n");
    }
    public static void main(String[] args) {
        convert("2026-12-04T00:15:00Z");
        convert("2026-12-31T20:00:00Z");
        convert("2026-07-01T12:00:00Z");
        convert("2026-03-08T06:59:00Z");
        convert("2026-03-08T07:00:00Z");
    }
}
