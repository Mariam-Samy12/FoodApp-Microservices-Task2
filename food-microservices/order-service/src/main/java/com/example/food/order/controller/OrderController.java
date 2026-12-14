package com.example.food.order.controller;

import com.example.food.order.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/orders")
    public String order(
            @RequestParam String customer,
            @RequestParam String item) {
        return orderService.placeOrder(customer, item);
    }

    @GetMapping("/orders")
    public List<String> orders() {
        return orderService.getOrders();
    }
}
