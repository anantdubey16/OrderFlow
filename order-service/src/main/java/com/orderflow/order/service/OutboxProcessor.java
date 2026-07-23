package com.orderflow.order.service;

import com.orderflow.order.domain.OutboxEvent;
import com.orderflow.order.domain.OutboxStatus;
import com.orderflow.order.repository.OutboxEventRepository;
import java.util.List;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Scheduled processor that reads pending outbox rows and publishes them.
 */
@Component
public class OutboxProcessor {

    private final OutboxEventRepository outboxEventRepository;

    public OutboxProcessor(OutboxEventRepository outboxEventRepository) {
        this.outboxEventRepository = outboxEventRepository;
    }

    /**
     * Publishes pending outbox events.
     */
    @Scheduled(fixedDelayString = "5000")
    public void publishPendingEvents() {
        List<OutboxEvent> events = outboxEventRepository.findTop50ByOrderByCreatedAtAsc();
        for (OutboxEvent event : events) {
            // TODO: publish to Kafka and mark as PUBLISHED
        }
    }
}
