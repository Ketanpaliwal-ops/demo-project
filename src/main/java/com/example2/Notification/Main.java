package com.example2.Notification;

public class Main {
    public static void main(String[] args) {
        String channel = args.length == 0 ? "popup" : args[0];
        NotificationService notification = switch (channel) {
            case "popup" -> new PopupNotificationService();
            case "email" -> new EmailService();
            case "fake-email" -> new FakeemailService();
            case "sms" -> new SmsService();
            default -> throw new IllegalArgumentException(
                    "Unknown notification channel: " + channel + ". Use popup, email, fake-email, or sms.");
        };
        OrderService order = new OrderService(notification);
        order.placeorder();
    }
}
