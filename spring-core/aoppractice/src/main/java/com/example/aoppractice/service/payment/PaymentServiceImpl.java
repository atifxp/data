package com.example.aoppractice.service.payment;

import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Override
    public void processPayment() {
        System.out.println("PaymentService: Processing payment");
    }
}