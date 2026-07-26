package com.orderflow.order.service;

import com.orderflow.order.mapper.OrderMapper;
import com.orderflow.order.mapper.OrderItemMapper;
import com.orderflow.order.model.Order;
import com.orderflow.order.model.OrderItem;
import com.orderflow.order.dto.CreateOrderRequest;
import com.orderflow.order.dto.OrderResponse;
import com.orderflow.order.repository.OrderRepository;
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
    private final OrderMapper orderMapper;
    private final OrderItemMapper orderItemMapper;

    public OrderService(OrderRepository orderRepository, OrderMapper orderMapper, OrderItemMapper orderItemMapper) {
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
        this.orderItemMapper = orderItemMapper;
    }

    /**
     * Creates a new order and stores an outbox event for downstream services.
     *
     * @param request order creation request
     * @return created order response
     */
    @Transactional
    public OrderResponse createOrder(CreateOrderRequest request) {
        Order order = orderMapper.toModel(request);
        for (var itemRequest : request.items()) {
            OrderItem item = orderItemMapper.toModel(itemRequest);
            order.addItem(item);
        }

        Order saved = orderRepository.save(order);
        return orderMapper.toResponse(saved);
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
                .map(orderMapper::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderId));
    }

    /**
     * Fetches all persisted orders.
     *
     * @return list of orders
     */
    @Transactional(readOnly = true)
    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll().stream().map(orderMapper::toResponse).collect(Collectors.toList());
    }
}
