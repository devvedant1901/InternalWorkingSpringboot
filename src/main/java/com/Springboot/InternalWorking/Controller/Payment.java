package com.Springboot.InternalWorking.Controller;

import com.Springboot.InternalWorking.Service.PaymentService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Payment {


    private final PaymentService paymentService;

    public Payment(PaymentService paymentService){
        this.paymentService = paymentService;
    }

    @RequestMapping("/payment")
    public void makePayment(){
         paymentService.pay();

        //System.out.println(payment);
    }
}
