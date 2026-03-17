package com.simpleorder.product_service.DTO;

import com.simpleorder.product_service.entity.Category;

import java.math.BigDecimal;

public record ProdResponse(
        Long prodId,
        String name,
        String description,
        Category category,
        BigDecimal price,
        Integer quantity
) {}
