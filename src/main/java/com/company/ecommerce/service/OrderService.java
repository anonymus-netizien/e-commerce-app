package com.company.ecommerce.service;

import com.company.ecommerce.enums.OrderStatus;

import java.util.Map;

public interface OrderService {

    Map<OrderStatus, Long> countOrdersByStatus();
}
