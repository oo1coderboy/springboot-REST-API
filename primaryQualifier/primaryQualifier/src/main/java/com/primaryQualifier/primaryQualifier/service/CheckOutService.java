package com.primaryQualifier.primaryQualifier.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CheckOutService{
    @Autowired
    private PaymentService paymentService ;

    public void checkingOutPayment(){
        paymentService.processPayment(200.89);
        System.out.println("Checking out function is called!");
    }
}
