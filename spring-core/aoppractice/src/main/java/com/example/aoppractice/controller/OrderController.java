package com.example.aoppractice.controller;

import com.example.aoppractice.service.order.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/order/create")
    public String createOrder() {
        orderService.createOrder();
        return "Order Created";
    }

    @GetMapping("/order/cancel")
    public String cancelOrder() {
        orderService.cancelOrder();
        return "Order Cancelled";
    }
}