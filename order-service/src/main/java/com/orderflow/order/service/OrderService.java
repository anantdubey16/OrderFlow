package com.orderflow.order.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.orderflow.order.domain.Order;
import com.orderflow.order.domain.OrderItem;
import com.orderflow.order.domain.OutboxEvent;
import com.orderflow.order.dto.CreateOrderItemRequest;
import com.orderflow.order.dto.CreateOrderRequest;
import com.orderflow.order.dto.OrderItemResponse;
import com.orderflow.order.dto.OrderResponse;
import com.orderflow.order.event.OrderCreatedEvent;
import com.orderflow.order.repository.OrderRepository;
import com.orderflow.order.repository.OutboxEventRepository;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Application service that handles order lifecycle operations.
 */
@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OutboxEventRepository outboxEventRepository;
    private final ObjectMapper objectMapper;

    public OrderService(OrderRepository orderRepository,
                        OutboxEventRepository outboxEventRepository,
                        ObjectMapper objectMapper) {
        this.orderRepository = orderRepository;
        this.outboxEventRepository = outboxEventRepository;
        this.objectMapper = objectMapper;
    }

    /**
     * Creates a new order and stores an outbox event for downstream services.
     *
     * @param request order creation request
     * @return created order response
     */
    @Transactional
    public OrderResponse createOrder(CreateOrderRequest request) {
        Order order = new Order(request.customerId(), request.currency());
        for (CreateOrderItemRequest itemRequest : request.items()) {
            order.addItem(new OrderItem(itemRequest.productId(), itemRequest.quantity(), itemRequest.unitPrice()));
        }

        Order saved = orderRepository.save(order);
        //persistOrderCreatedEvent(saved);
        return toResponse(saved);
    }

    /**
     * Fetches an order by its identifier.
     *
     * @param orderId order identifier
     * @return order response
     */
    @Transactional(readOnly = true)
    public OrderResponse getOrder(Long orderId) {
        return orderRepository.findById(orderId)
                .map(this::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderId));
    }

    /**
     * Fetches all persisted orders.
     *
     * @return list of orders
     */
    @Transactional(readOnly = true)
    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * Persists the order-created event in the outbox table.
     *
     * @param order persisted order aggregate
     */
    private void persistOrderCreatedEvent(Order order) {
        try {
            OrderCreatedEvent event = new OrderCreatedEvent(
                    java.util.UUID.randomUUID(),
                    order.getId(),
                    order.getCustomerId(),
                    order.getStatus(),
                    order.getTotalAmount(),
                    order.getCurrency(),
                    order.getItems().stream()
                            .map(item -> new OrderItemResponse(
                                    item.getProductId(),
                                    item.getQuantity(),
                                    item.getUnitPrice(),
                                    item.getTotalPrice()))
                            .toList(),
                    Instant.now()
            );
            outboxEventRepository.save(new OutboxEvent(
                    "Order",
                    order.getId(),
                    "OrderCreated",
                    objectMapper.writeValueAsString(event)
            ));
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Failed to serialize order created event", e);
        }
    }

    /**
     * Maps a domain order to the API response model.
     *
     * @param order order aggregate
     * @return response DTO
     */
    private OrderResponse toResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getCustomerId(),
                order.getStatus(),
                order.getTotalAmount(),
                order.getCurrency(),
                order.getItems().stream()
                        .map(item -> new OrderItemResponse(
                                item.getProductId(),
                                item.getQuantity(),
                                item.getUnitPrice(),
                                item.getTotalPrice()))
                        .toList()
        );
    }
}
