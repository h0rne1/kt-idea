import java.util.Objects;

public interface Notification {
    static String getRoutingKey(Notification notification) {
        Objects.requireNonNull(notification, "notification");
        if (notification instanceof EmailNotification) {
            return "email";
        }
        if (notification instanceof SmsNotification) {
            return "sms";
        }
        if (notification instanceof PushNotification) {
            return "push";
        }
        throw new IllegalArgumentException("Unknown notification type: " + notification.getClass().getName());
    }

    public static final class SmsNotification implements Notification {
        private final String phoneNumber;

        public SmsNotification(String phoneNumber) {
            this.phoneNumber = phoneNumber;
        }

        public String phoneNumber() {
            return phoneNumber;
        }
    }
}

final class EmailNotification implements Notification {
    private final String emailAddress;

    EmailNotification(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public String emailAddress() {
        return emailAddress;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof EmailNotification)) {
            return false;
        }
        EmailNotification notification = (EmailNotification) other;
        return Objects.equals(emailAddress, notification.emailAddress);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(emailAddress);
    }

    @Override
    public String toString() {
        return "EmailNotification[emailAddress=" + emailAddress + "]";
    }
}

final class PushNotification implements Notification {
    private final String deviceToken;

    PushNotification(String deviceToken) {
        this.deviceToken = deviceToken;
    }

    public String deviceToken() {
        return deviceToken;
    }
}
