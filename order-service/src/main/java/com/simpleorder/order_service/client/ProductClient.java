package com.simpleorder.order_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@FeignClient(name="product-service")
public interface ProductClient {
    @GetMapping("/products/priceById/{id}")
    BigDecimal getPriceById(@PathVariable Long id);
    @GetMapping("/products/quantityById/{id}")
    Integer getQuantityById(@PathVariable Long id);
    @PutMapping("/products/updatePrice/{id}")
    void updateQuantityById(@PathVariable Long id, @RequestParam Integer quantity);
}
