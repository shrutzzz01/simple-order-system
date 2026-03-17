package com.simpleorder.order_service.DTO;
import com.simpleorder.order_service.entity.*;

import java.math.*;
import java.util.*;

public record OrderResponse(
        String orderNumber,
        String username,
        Address address,
        Status status,
        List<OrderItem> orderItems,
        BigDecimal totalAmount
) {
}
