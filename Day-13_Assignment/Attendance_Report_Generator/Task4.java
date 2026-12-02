import java.time.LocalDate;

record AttendanceRecord(String learnerId, String name, LocalDate date, String status) { }

public class Task4 {
    public static void main(String[] args) {
        AttendanceRecord original = new AttendanceRecord("L101", "Asha", LocalDate.parse("2024-03-01"), "P");
        System.out.println("Original: " + original);
        System.out.println("Status: " + original.status());
        // original.status = "A"; // Compile-time error: record field is private and final.
        // original.setStatus("A"); // Compile-time error: no setter exists.
        AttendanceRecord updated = new AttendanceRecord(original.learnerId(), original.name(), original.date(), "A");
        System.out.println("New record: " + updated);
        System.out.println("Original status remains: " + original.status());
    }
}
