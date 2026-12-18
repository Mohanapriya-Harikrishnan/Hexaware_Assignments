import java.math.BigDecimal;

public class Payment {
    private final int paymentId;
    private final BigDecimal amount;

    public Payment(int paymentId, BigDecimal amount) {
        this.paymentId = paymentId;
        this.amount = amount;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
