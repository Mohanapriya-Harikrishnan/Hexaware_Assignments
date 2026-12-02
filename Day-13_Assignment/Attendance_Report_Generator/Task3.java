import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Task3 {
    public static void main(String[] args) {
        String[] lines = {
            "L101|Asha|2024-03-01|P",
            "L102|Ravi|2024-03-01|A",
            "L103|Priya|2024-02-30|P",
            "L104|John|2024-03-01|X",
            "L105|Meena|2024-03-01",
            "L106||2024-03-01|P",
            "101|Sam|2024-03-01|P",
            "L107|Anu|2024-03-01|"
        };
        for (String line : lines) {
            String[] parts = line.split("\\|", -1);
            String error = "";
            if (parts.length != 4) error = "Expected four fields";
            else if (!parts[0].matches("L[0-9]+")) error = "Invalid learner ID";
            else if (parts[1].isBlank()) error = "Name is empty";
            else if (!parts[3].equals("P") && !parts[3].equals("A")) error = "Invalid status";
            else {
                try {
                    if (!parts[2].matches("[0-9]{4}-[0-9]{2}-[0-9]{2}")) error = "Invalid date format";
                    else LocalDate.parse(parts[2]);
                } catch (DateTimeParseException e) { error = "Invalid date"; }
            }
            if (error.isEmpty()) System.out.println("Valid: " + String.join(" | ", parts));
            else System.out.println("Malformed: " + line + " -> " + error);
        }
    }
}
