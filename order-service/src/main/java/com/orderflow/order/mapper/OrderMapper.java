package com.orderflow.order.mapper;

import com.orderflow.order.dto.CreateOrderRequest;
import com.orderflow.order.dto.OrderResponse;
import com.orderflow.order.model.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Maps orders between API DTOs and domain models.
 */
@Mapper(componentModel = "spring", uses = OrderItemMapper.class)
public interface OrderMapper {

    /**
     * Converts a create-order request to a domain order.
     *
     * @param request create-order request
     * @return domain order
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "totalAmount", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "items", ignore = true)
    Order toModel(CreateOrderRequest request);

    /**
     * Converts a domain order to a response DTO.
     *
     * @param order domain order
     * @return response DTO
     */
    OrderResponse toResponse(Order order);
}
