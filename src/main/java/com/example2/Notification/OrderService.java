package com.example2.Notification;

import com.example3.orderPaymentService.PaymentService;

public class OrderService {
    NotificationService notification;
    public OrderService(NotificationService notification) {
        this.notification = notification;
    }
public  OrderService() {

}

    public void placeorder(){
        System.out.println("Order Placed");
        notification.Sendnotification();
    }
    public void setNotification(NotificationService notification) {
        this.notification = notification;
    }


}
