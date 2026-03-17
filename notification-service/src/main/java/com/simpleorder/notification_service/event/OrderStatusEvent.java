package com.simpleorder.notification_service.event;

public record OrderStatusEvent(
        String orderNumber,
        String username,
        String status
) {
}
