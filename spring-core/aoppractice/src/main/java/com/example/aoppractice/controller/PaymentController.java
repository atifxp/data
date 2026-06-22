package com.example.aoppractice.controller;

import com.example.aoppractice.service.payment.PaymentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/payment/pay")
    public String makePayment() {
        paymentService.processPayment();
        return "Payment Done";
    }
}