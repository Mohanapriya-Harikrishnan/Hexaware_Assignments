import java.io.*;
import java.nio.file.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.*;
class PaymentException extends Exception { PaymentException(String m) { super(m); } }
class ValidationException extends PaymentException { ValidationException(String m) { super(m); } }
class ReconciliationException extends PaymentException { ReconciliationException(String m) { super(m); } }
public class Main {
    static void process(int test) throws PaymentException {
        if (test == 1) throw new ValidationException("Invalid payment");
        if (test == 2) throw new ReconciliationException("Settlement mismatch");
        if (test == 3) throw new PaymentException("Payment processing failed");
    }
    public static void main(String[] args) {
        for (int i = 1; i <= 3; i++) {
            try { process(i); }
            catch (ValidationException e) { System.out.println("Validation: " + e.getMessage()); }
            catch (ReconciliationException e) { System.out.println("Reconciliation: " + e.getMessage()); }
            catch (PaymentException e) { System.out.println("Payment: " + e.getMessage()); }
        }
    }
}
