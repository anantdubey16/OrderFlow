package com.orderflow.order.dto;

import java.math.BigDecimal;

/**
 * API response model for a single order item.
 *
 * @param productId product identifier
 * @param quantity quantity requested
 * @param unitPrice unit price
 * @param totalPrice line total
 */
public record OrderItemResponse(
        Long productId,
        int quantity,
        BigDecimal unitPrice,
        BigDecimal totalPrice
) {
}
