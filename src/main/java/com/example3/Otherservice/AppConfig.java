package com.example3.Otherservice;
import com.example3.orderPaymentService.CardPayment;
import com.example3.orderPaymentService.PaymentService;
import com.example3.orderPaymentService.UPI_Payment;
import org.ketan.CartService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan("com.example3")
public class AppConfig {
    @Bean
    public User user() {
        return new User("Ketan", 20);


    }
    @Bean
    CartService cartService() {
        return new CartService();
    }
    @Bean("cp")  // priority for bean as compare to component annotation in CardPayment class
    public PaymentService createCardService() {
        return new CardPayment();
    }
    @Bean("up")
    @Primary
    // @Qualifier can be used
    public PaymentService createUPIService() {
        return new UPI_Payment();
    }
    @Bean
//    public orderService orderService(@Qualifier("cp") PaymentService paymentService) {
    //        return new orderService(paymentService);
/*  -> when constructor injection is used then we can use this method to create the bean and inject the dependency
    */
    public orderService orderService(PaymentService paymentService) {

        return new orderService(paymentService);
    }
  //  public orderService orderService() {
//        PaymentService payment  = paymentService;
//       orderService orderService = new orderService();   no need
//
//        orderService.setPaymentService(payment);
//        return orderService;
      //  return new orderService();
   // }


    }


