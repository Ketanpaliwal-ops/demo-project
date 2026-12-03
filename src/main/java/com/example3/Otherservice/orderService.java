package com.example3.Otherservice;

import com.example3.orderPaymentService.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;


//@Component
class orderService {

    private  PaymentService paymentService;

    public orderService(PaymentService paymentService) {  // constructor injection
        this.paymentService = paymentService;
    }


//
//    @Autowired
//
//    public void setPaymentService(@Qualifier("cp") PaymentService paymentService) {
//        this.paymentService = paymentService;
//    }





    public void placeorder(){

        paymentService.pay();  //DJ
        System.out.println("Order Placed ");
    }
}
