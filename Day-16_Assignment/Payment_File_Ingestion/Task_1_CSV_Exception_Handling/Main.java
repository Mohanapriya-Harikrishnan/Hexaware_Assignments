import java.io.*;
import java.nio.file.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.*;
class InvalidAmountException extends Exception {
    InvalidAmountException(String message, Throwable cause) { super(message, cause); }
}
public class Main {
    static BigDecimal validate(String value) throws InvalidAmountException {
        try {
            BigDecimal amount = new BigDecimal(value);
            if (amount.signum() <= 0) throw new IllegalArgumentException("Amount must be positive");
            return amount;
        } catch (IllegalArgumentException e) {
            throw new InvalidAmountException("Invalid amount: " + value, e);
        }
    }
    public static void main(String[] args) throws IOException {
        int success = 0, failed = 0;
        try (BufferedReader reader = Files.newBufferedReader(Path.of("payments.csv"));
             PrintWriter errors = new PrintWriter("errors.csv")) {
            errors.println("row,payment_id,error_type,cause");
            reader.readLine();
            String line; int row = 1;
            while ((line = reader.readLine()) != null) {
                row++;
                String[] data = line.split(",", -1);
                try {
                    if (data.length != 3) throw new IllegalArgumentException("Expected three fields");
                    validate(data[2]);
                    success++;
                } catch (InvalidAmountException e) {
                    failed++;
                    String type = e.getCause().getClass().getSimpleName();
                    errors.println(row + "," + data[0] + "," + type + "," + e.getMessage());
                    System.out.println("Row " + row + ": " + e + " | Cause: " + e.getCause());
                } catch (IllegalArgumentException e) {
                    failed++;
                    errors.println(row + "," + data[0] + "," + e.getClass().getSimpleName() + ",Invalid row");
                }
            }
        }
        System.out.println("Successful: " + success + " | Failed: " + failed);
    }
}
