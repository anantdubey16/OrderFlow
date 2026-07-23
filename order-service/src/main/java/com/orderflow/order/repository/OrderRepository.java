package com.orderflow.order.repository;

import com.orderflow.order.domain.Order;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * JPA repository for order aggregates.
 */
public interface OrderRepository extends JpaRepository<Order, Long> {

    /**
     * Returns all orders for a customer.
     *
     * @param customerId customer identifier
     * @return matching orders
     */
    List<Order> findByCustomerId(Long customerId);
}
