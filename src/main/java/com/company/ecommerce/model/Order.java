package com.company.ecommerce.model;

import com.company.ecommerce.enums.OrderStatus;
import com.company.ecommerce.enums.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {
    private int id;
    private OrderStatus status;
    private PaymentMethod paymentMethod;
}
