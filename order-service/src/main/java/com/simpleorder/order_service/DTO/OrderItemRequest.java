package com.simpleorder.order_service.DTO;

public record OrderItemRequest(
        Long productId,
        Integer quantity
) {
}
