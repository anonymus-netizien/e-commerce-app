package com.company.ecommerce.controller;

import com.company.ecommerce.enums.OrderStatus;
import com.company.ecommerce.service.OrderService;

import java.util.Map;

public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Order status methods
    public Map<OrderStatus, Long> countOrdersByStatus() {
        return orderService.countOrdersByStatus();
    }
}
