package com.orderflow.order.event;

import com.orderflow.order.dto.OrderItemResponse;
import com.orderflow.order.domain.OrderStatus;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Event published when a new order is created.
 *
 * @param eventId unique event identifier
 * @param orderId order identifier
 * @param customerId customer identifier
 * @param status order status at creation time
 * @param totalAmount order total
 * @param currency order currency
 * @param items item payload
 * @param createdAt event timestamp
 */
public record OrderCreatedEvent(
        UUID eventId,
        Long orderId,
        Long customerId,
        OrderStatus status,
        BigDecimal totalAmount,
        String currency,
        List<OrderItemResponse> items,
        Instant createdAt
) {
}
