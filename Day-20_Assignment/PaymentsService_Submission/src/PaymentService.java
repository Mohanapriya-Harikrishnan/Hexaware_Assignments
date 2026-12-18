public class PaymentService {
    public void processPayment(Payment payment) {
        if (payment == null || payment.getAmount() == null
                || payment.getAmount().signum() <= 0) {
            System.out.println("Invalid payment");
            return;
        }
        System.out.println("Payment processed successfully");
    }
}
