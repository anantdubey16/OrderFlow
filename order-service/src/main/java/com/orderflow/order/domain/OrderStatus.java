package com.orderflow.order.domain;

/**
 * Lifecycle states for an order.
 */
public enum OrderStatus {
    PENDING,
    INVENTORY_RESERVED,
    PAYMENT_PROCESSING,
    PAYMENT_COMPLETED,
    SHIPPING,
    COMPLETED,
    CANCELLED,
    FAILED
}
