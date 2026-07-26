package com.orderflow.order.model;

/**
 * Processing status for outbox events.
 */
public enum OutboxStatus {
    PENDING,
    PUBLISHED,
    FAILED
}
