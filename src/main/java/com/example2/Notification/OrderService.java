package com.example2.Notification;

public class OrderService {
    private final NotificationService notification;

    public OrderService(NotificationService notification) {
        this.notification = notification;
    }
    public void placeorder() {
        System.out.println("Order Placed");
        notification.Sendnotification();
    }
}
