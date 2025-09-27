package com.Springboot.InternalWorking.Service;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name="payment.provider" , havingValue = "Stripe")
public class StripePay implements PaymentService{

    @Override
    public String pay() {
        String payment = "Stripe Payment";
        System.out.println("Payment Received From: " + payment);
        return "Payment received From " + payment;
    }
}
