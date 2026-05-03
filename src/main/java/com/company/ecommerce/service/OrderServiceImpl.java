package com.company.ecommerce.service;

import com.company.ecommerce.enums.OrderStatus;
import com.company.ecommerce.model.Order;
import com.company.ecommerce.repository.OrderRepository;

import java.util.Map;
import java.util.stream.Collectors;

public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public Map<OrderStatus, Long> countOrdersByStatus() {
        return orderRepository.findAll()
                .stream()
                .collect(Collectors.groupingBy(Order::getStatus, Collectors.counting()));
    }
}
