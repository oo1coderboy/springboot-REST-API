package com.primaryQualifier.primaryQualifier.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class DefaultPaymentService implements PaymentService{
    @Override
    public void processPayment(double amount) {
        System.out.println("Payment done through ---> DefaultPaymentService");
    }
}
