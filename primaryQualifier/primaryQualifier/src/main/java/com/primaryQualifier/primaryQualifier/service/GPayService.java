package com.primaryQualifier.primaryQualifier.service;

import org.springframework.stereotype.Service;

@Service
public class GPayService implements PaymentService{
    @Override
    public void processPayment(double amount) {
        System.out.println("Payment done through--> GPayService");
    }
}
