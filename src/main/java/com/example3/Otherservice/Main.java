package com.example3.Otherservice;

import com.example3.orderPaymentService.PaymentService;
import org.ketan.CartService;
import org.springframework.context.ApplicationContext;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.stereotype.Component;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {


        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);// AppConfig.class is the
        // Reflection of the class which is annotated with @Configuration and @ComponentScan

        //order service

        orderService order = context.getBean(orderService.class);
        order.placeorder();



//        CartService cartService = context.getBean(CartService.class); //-> Another project dependency
//        cartService.addToCart();

        User user = context.getBean(User.class);
        System.out.println(user.getName());

        // payment service
//       PaymentService paymentService = context.getBean(PaymentService.class);
//        paymentService.pay();


//     PaymentService paymentService = new PaymentService();
//        OrderService orderService = new OrderService(paymentService);
//
//        orderService.placeorder();

//        Student s1 = new Student();
//        Class<Student> studentClass = Student.class;


    }
    /*
    c 1 hold the whole metadata of clean teh glass , c1 variable handle the metadata
    class Name - Kean
    field - name age
    Constructor - Student()
    Method = > getattendence() , print()
     */

//   static class Student{
//        private String name;
//        private int age ;
//        public Student(){
//
//        }
//    }
//    public void getAttendence(){
//
//    }
//    public void print(){
//

//    }

}
