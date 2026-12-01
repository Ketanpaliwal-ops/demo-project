package com.example2.Notification;

public class FakeemailService implements NotificationService{


    @Override
    public void Sendnotification() {
        System.out.println("Sending Fake Email notification");
    }
}
