package com.Springboot.InternalWorking.Service;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name="payment.provider" , havingValue = "Razor")
public class RazorPay implements PaymentService{

    @Override
    public String pay(){
        String payment = "RazorPay Payment";
        System.out.println("Payment Received From: " + payment);
        return "Payment Received From " + payment;
    }
}
