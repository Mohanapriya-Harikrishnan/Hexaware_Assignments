import java.util.Locale;

public class Task2 {
    public static void main(String[] args) {
        String[] ids = {"L101", "L102", "L103"};
        String[] names = {" Asha ", " Ravi ", " Priya "};
        int[] present = {18, 16, 20};
        int total = 20;
        String title = String.join(" - ", "Attendance Report", "Java Batch");
        String line = "-".repeat(52);
        System.out.println(title);
        System.out.println(line);
        System.out.println(String.format("%-8s %-15s %7s %7s %10s", "ID", "Name", "Present", "Total", "Attendance"));
        System.out.println(line);
        for (int i = 0; i < ids.length; i++) {
            String name = names[i].strip();
            if (name.length() > 15) name = name.substring(0, 15);
            String number = ids[i].substring(1);
            double percent = present[i] * 100.0 / total;
            System.out.println(String.format(Locale.ROOT, "%-8s %-15s %7d %7d %9.2f%%", "L" + number, name, present[i], total, percent));
        }
        System.out.println(line);
    }
}
