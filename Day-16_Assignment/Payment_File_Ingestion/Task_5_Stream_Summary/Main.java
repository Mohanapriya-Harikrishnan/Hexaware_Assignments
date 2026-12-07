import java.io.*;
import java.nio.file.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.*;
public class Main {
    record Payment(String mode, BigDecimal amount) {}
    public static void main(String[] args) throws IOException {
        List<Payment> valid = new ArrayList<>();
        List<String> failures = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(Path.of("payments.csv"))) {
            reader.readLine(); String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);
                if (data.length != 3) { failures.add("MalformedRow"); continue; }
                try {
                    BigDecimal amount = new BigDecimal(data[2]);
                    if (amount.signum() <= 0) failures.add("InvalidAmountException");
                    else valid.add(new Payment(data[1], amount));
                } catch (NumberFormatException e) { failures.add("NumberFormatException"); }
            }
        }
        Map<String, Long> counts = failures.stream().collect(Collectors.groupingBy(
            type -> type, TreeMap::new, Collectors.counting()));
        Map<String, BigDecimal> totals = valid.stream().collect(Collectors.groupingBy(
            Payment::mode, TreeMap::new, Collectors.reducing(BigDecimal.ZERO, Payment::amount, BigDecimal::add)));
        String report = "ERROR SUMMARY\nTotal rows: " + (valid.size()+failures.size()) + "\nSuccessful: " + valid.size() + "\nFailed: " + failures.size() + "\nFailures by type: " + counts + "\nValid amount by payment mode: " + totals;
        System.out.println(report);
        Files.writeString(Path.of("error_summary.txt"), report + System.lineSeparator());
    }
}
