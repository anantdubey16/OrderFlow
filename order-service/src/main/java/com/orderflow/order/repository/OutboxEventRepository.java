package com.orderflow.order.repository;

import com.orderflow.order.domain.OutboxEvent;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * JPA repository for the outbox event table.
 */
public interface OutboxEventRepository extends JpaRepository<OutboxEvent, UUID> {

    /**
     * Returns the oldest pending outbox candidates first.
     *
     * @return up to 50 outbox events ordered by creation time
     */
    List<OutboxEvent> findTop50ByOrderByCreatedAtAsc();
}
