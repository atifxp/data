package com.example.aoppractice.service.order;

import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {

    @Override
    public void createOrder() {
        System.out.println("OrderService: Creating order");
    }

    @Override
    public void cancelOrder() {
        System.out.println("OrderService: Cancelling order");
    }
}