package com.simpleorder.order_service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;

import java.math.BigDecimal;

@Embeddable
@Data
public class OrderItem {
    private Long productId;
    @Column
    private Integer quantity;
    @Column(updatable = false)
    private BigDecimal prodPrice;
}
