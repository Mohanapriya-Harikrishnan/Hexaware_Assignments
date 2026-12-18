import java.math.BigDecimal;

public class RefundService {
    public void generateRefundReport() {
        System.out.println("Refund report under development");
    }

    public boolean validateRefund(BigDecimal amount) {
        return amount != null && amount.signum() > 0;
    }

    public boolean validateRefund(BigDecimal refundAmount, BigDecimal paymentAmount) {
        return validateRefund(refundAmount)
                && paymentAmount != null
                && paymentAmount.signum() > 0
                && refundAmount.compareTo(paymentAmount) <= 0;
    }
}
