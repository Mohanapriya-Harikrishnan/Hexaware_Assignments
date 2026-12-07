import java.io.*;
import java.nio.file.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.*;
public class Main {
    public static void main(String[] args) {
        try { Integer.parseInt("abc"); }
        catch (NumberFormatException e) { System.out.println("Invalid amount: " + e.getMessage()); }
        try (BufferedReader reader = Files.newBufferedReader(Path.of("missing.csv"))) {
            System.out.println(reader.readLine());
        } catch (IOException e) { System.out.println("File error: " + e.getMessage()); }
    }
}
