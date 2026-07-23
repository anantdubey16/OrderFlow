package com.orderflow.order.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

/**
 * Request payload used to create a new order.
 *
 * @param customerId customer identifier
 * @param currency order currency
 * @param items order items
 */
public record CreateOrderRequest(
        @NotNull Long customerId,
        @NotNull String currency,
        @NotEmpty @Valid List<CreateOrderItemRequest> items
) {
}
