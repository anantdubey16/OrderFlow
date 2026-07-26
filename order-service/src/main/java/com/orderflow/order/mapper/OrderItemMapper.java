package com.orderflow.order.mapper;

import com.orderflow.order.dto.CreateOrderItemRequest;
import com.orderflow.order.dto.OrderItemResponse;
import com.orderflow.order.model.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Maps order item requests and entities.
 */
@Mapper(componentModel = "spring")
public interface OrderItemMapper {

    /**
     * Converts a request payload to a domain item.
     *
     * @param request item request
     * @return domain item
     */
    @Mapping(target = "order", ignore = true)
    @Mapping(target = "id", ignore = true)
    OrderItem toModel(CreateOrderItemRequest request);

    /**
     * Converts a domain item to a response DTO.
     *
     * @param item domain item
     * @return response DTO
     */
    OrderItemResponse toResponse(OrderItem item);
}
