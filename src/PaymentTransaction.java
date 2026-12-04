import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Objects;

public final class PaymentTransaction {
    private final String id;
    private final BigDecimal amount;
    private final PaymentStatus status;
    private final LocalDateTime createdAt;

    public PaymentTransaction(String id, BigDecimal amount, PaymentStatus status, LocalDateTime createdAt) {
        this.id = id;
        this.amount = amount;
        this.status = status;
        this.createdAt = createdAt;
    }

    public String id() {
        return id;
    }

    public BigDecimal amount() {
        return amount;
    }

    public PaymentStatus status() {
        return status;
    }

    public LocalDateTime createdAt() {
        return createdAt;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof PaymentTransaction)) {
            return false;
        }
        PaymentTransaction transaction = (PaymentTransaction) other;
        return Objects.equals(id, transaction.id)
                && Objects.equals(amount, transaction.amount)
                && status == transaction.status
                && Objects.equals(createdAt, transaction.createdAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, amount, status, createdAt);
    }

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "PaymentTransaction[id=%s, amount=%s RUB, status=%s, createdAt=%s]",
                id, amount.toPlainString(), status.name().toLowerCase(Locale.ROOT), createdAt);
    }
}
