import java.io.*;
import java.nio.file.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.*;
class AuditWriter implements AutoCloseable {
    private final BufferedWriter writer;
    AuditWriter() throws IOException { writer = Files.newBufferedWriter(Path.of("audit.txt")); }
    void log(String message) throws IOException { writer.write(message); writer.newLine(); }
    public void close() throws IOException { writer.close(); System.out.println("1. AuditWriter closed"); }
}
class TrackedReader extends BufferedReader {
    TrackedReader(Reader reader) { super(reader); }
    public void close() throws IOException { super.close(); System.out.println("2. BufferedReader closed"); }
}
public class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedReader reader = new TrackedReader(Files.newBufferedReader(Path.of("payments.csv")));
             AuditWriter audit = new AuditWriter()) {
            reader.readLine(); int count = 0;
            while (reader.readLine() != null) count++;
            audit.log("Rows read: " + count);
            System.out.println("Rows read: " + count);
        }
    }
}
