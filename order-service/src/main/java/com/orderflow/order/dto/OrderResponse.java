package com.orderflow.order.dto;

import com.orderflow.order.domain.OrderStatus;
import java.math.BigDecimal;
import java.util.List;

/**
 * API response model for an order.
 *
 * @param orderId order identifier
 * @param customerId customer identifier
 * @param status current order status
 * @param totalAmount total order amount
 * @param currency currency code
 * @param items order items
 */
public record OrderResponse(
        Long orderId,
        Long customerId,
        OrderStatus status,
        BigDecimal totalAmount,
        String currency,
        List<OrderItemResponse> items
) {
}
