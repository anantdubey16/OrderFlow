package com.orderflow.order.domain;

/**
 * Processing status for outbox events.
 */
public enum OutboxStatus {
    PENDING,
    PUBLISHED,
    FAILED
}
