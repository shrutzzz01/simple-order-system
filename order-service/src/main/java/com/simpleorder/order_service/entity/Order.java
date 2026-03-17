package com.simpleorder.order_service.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.*;
import java.math.BigDecimal;

@Entity
@Data
@Table(name="orders")
public class Order {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false, unique = true)
    private String orderNumber;
    @Column(nullable=false)
    private String username;
    @Column(nullable = false)
    @Embedded
    private Address address;
    @Column(nullable=false)
    @Enumerated(EnumType.STRING)
    private Status status;
    @ElementCollection
    private List<OrderItem> orderItems;
    @Column(precision = 10, scale = 2)
    private BigDecimal totalAmount;
    @Column(updatable = false, nullable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;
}
