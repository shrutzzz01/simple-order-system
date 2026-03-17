package com.simpleorder.order_service.event;

import com.simpleorder.order_service.entity.Status;

public record OrderStatusEvent(
        String orderNumber,
        String username,
        Status status
) {
}
