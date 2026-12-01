package com.example2.Notification;

import org.springframework.core.annotation.Order;

public class Main {
public static void main (String[] args){
    NotificationService notification = new FakeemailService();

    //OrderService order = new OrderService(notification);
    OrderService order = new OrderService();
    order.setNotification(notification);
    order.placeorder();

}
}
// a class should ask what it needs and not build everythings itself
