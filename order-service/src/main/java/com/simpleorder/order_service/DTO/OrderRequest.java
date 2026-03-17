package com.simpleorder.order_service.DTO;

import com.simpleorder.order_service.entity.Address;
import com.simpleorder.order_service.entity.OrderItem;

import java.util.List;

public record OrderRequest(
        Address address,
        List<OrderItemRequest> orderItems
) {
}
