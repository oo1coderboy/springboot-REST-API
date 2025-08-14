package com.primaryQualifier.primaryQualifier.controller;

import com.primaryQualifier.primaryQualifier.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StopWatch;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class ProductController {

    @Autowired
    private PaymentService paymentService;

    @GetMapping("/pay")
    public void payAmount() {
        StopWatch stopWatch = new StopWatch();
        stopWatch.start("PaymentTask");

        paymentService.processPayment(203.5);
        System.out.println("Product controller method is called!");

        stopWatch.stop();
        String timer = stopWatch.prettyPrint();
        System.out.println(timer);
    }
}
