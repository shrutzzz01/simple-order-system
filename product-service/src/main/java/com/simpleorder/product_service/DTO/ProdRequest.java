package com.simpleorder.product_service.DTO;

import com.simpleorder.product_service.entity.Category;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProdRequest(
        @NotBlank
        String name,
        String description,
        Category category,
        @Positive(message="Price should be greater than zero")
        BigDecimal price,
        @Positive(message="Quantity cannot be negative")
        Integer quantity
) {}
