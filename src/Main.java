import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class Main {
    @SuppressWarnings("auxiliaryclass") // Реализации Notification по условию объявлены в одном файле.
    public static void main(String[] args) {
        PaymentTransaction transaction = new PaymentTransaction(
                "tx-1", new BigDecimal("100.50"), PaymentStatus.SUCCESS, LocalDateTime.now());
        System.out.println(transaction);

        List<Notification> notifications = List.of(
                new EmailNotification("user@example.com"),
                new Notification.SmsNotification("+79990000000"),
                new PushNotification("device-1"));
        for (Notification notification : notifications) {
            System.out.println(Notification.getRoutingKey(notification));
        }

        Customer customer = new Customer("user@example.com", "Анна", 20);
        System.out.println("Customer is valid: " + Validator.validate(customer).isEmpty());

        new DataProcessor().process();
    }

    private static final class Customer {
        @NotNull
        private final String email;

        @Length(max = 12)
        private final String name;

        @Range(min = 18, max = 120)
        private final int age;

        private Customer(String email, String name, int age) {
            this.email = email;
            this.name = name;
            this.age = age;
        }
    }
}
