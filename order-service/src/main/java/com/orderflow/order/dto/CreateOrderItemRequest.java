package com.orderflow.order.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * Request payload for a single order item.
 *
 * @param productId product identifier
 * @param quantity quantity requested
 * @param unitPrice unit price
 */
public record CreateOrderItemRequest(
        @NotNull Long productId,
        @Min(1) int quantity,
        @NotNull BigDecimal unitPrice
) {
}
