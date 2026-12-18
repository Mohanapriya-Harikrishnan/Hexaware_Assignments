import java.math.BigDecimal;

public class RefundServiceTest {
    static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
        System.out.println("PASS: " + message);
    }

    public static void main(String[] args) {
        RefundService service = new RefundService();
        BigDecimal paid = new BigDecimal("5000.00");
        check(service.validateRefund(new BigDecimal("1000"), paid), "partial refund");
        check(service.validateRefund(new BigDecimal("5000"), paid), "full refund");
        check(!service.validateRefund(new BigDecimal("5000.01"), paid), "excess refund");
        check(!service.validateRefund(BigDecimal.ZERO, paid), "zero refund");
        check(!service.validateRefund(new BigDecimal("-1"), paid), "negative refund");
        check(!service.validateRefund(null, paid), "null refund");
        check(!service.validateRefund(BigDecimal.ONE, null), "null payment");
        check(!service.validateRefund(BigDecimal.ONE, BigDecimal.ZERO), "zero payment");
    }
}
