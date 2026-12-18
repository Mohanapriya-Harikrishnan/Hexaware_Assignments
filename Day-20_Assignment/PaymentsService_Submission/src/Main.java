import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Payment payment = new Payment(101, new BigDecimal("7000"));
        PaymentService service = new PaymentService();
        service.processPayment(payment);

        RefundService refund = new RefundService();
        System.out.println("Refund valid: " +
                refund.validateRefund(new BigDecimal("1000")));
    }
}
