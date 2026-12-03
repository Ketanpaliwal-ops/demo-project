package com.example3.orderPaymentService;

import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Component
//@Primary // can use this as a main from two implementation class of same interface
//Qualifier("up")
public class UPI_Payment implements PaymentService {
    @Override
    public void pay() {
        System.out.println("Payment Done by UPI ");
    }
}
