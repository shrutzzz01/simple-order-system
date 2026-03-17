package com.simpleorder.product_service.repository;

import com.simpleorder.product_service.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.*;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findByProdId(Long prodId);
    Optional<Product> findByName(String name);
    List<Product> findByCategory(Category category);
    List<Product> findByDescriptionContaining(String keyword);
    List<Product> findByPriceBetweenAndCategory(BigDecimal minPrice, BigDecimal maxPrice, Category category);
}
