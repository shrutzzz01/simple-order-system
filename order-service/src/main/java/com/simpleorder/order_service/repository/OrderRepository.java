package com.simpleorder.order_service.repository;

import com.simpleorder.order_service.DTO.OrderResponse;
import com.simpleorder.order_service.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    Optional<Order> findById(Long id);
    Optional<Order> findByOrderNumberAndUsername(String orderNumber, String username);
    Optional<Order> findByOrderNumber(String orderNumber);
    List<Order> findByStatus(String status);
    boolean existsByOrderNumber(String orderNumber);
    List<Order> findByUsername(String username);
    List<Order> findTop5ByUsernameOrderByCreatedAtDesc(String username);
    void deleteById(Long id);
}
