package com.simpleorder.order_service.controller;

import com.simpleorder.order_service.DTO.*;
import com.simpleorder.order_service.entity.Order;
import com.simpleorder.order_service.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
    @PostMapping
    public ResponseEntity<String> createOrder(@RequestBody OrderRequest orderRequest, @RequestHeader("loggedInUser") String username) throws InterruptedException{
        return ResponseEntity.ok("Order placed! Order Number: " +orderService.createOrder(orderRequest, username));
    }
    @GetMapping("/{orderNumber}")
    public OrderResponse findByOrderNumber(@PathVariable String orderNumber, @RequestHeader("loggedInUser") String username){
        Order order=orderService.findByOrderNumberAndUsername(orderNumber, username).orElseThrow(()->new RuntimeException("No order found!!"));
        return new OrderResponse(order.getOrderNumber(), order.getUsername(), order.getAddress(), order.getStatus(), order.getOrderItems(), order.getTotalAmount());
    }
    @GetMapping("/my-orders")
    public ResponseEntity<List<Order>> getByUsername(@RequestHeader("loggedInUser") String username){
        return ResponseEntity.ok(orderService.findByUsername(username));
    }
    @PutMapping("/cancel/{orderNumber}")
    public ResponseEntity<String> cancelOrder(@PathVariable String orderNumber, @RequestHeader("loggedInUser") String username) throws InterruptedException{
        return ResponseEntity.ok(orderService.cancelOrder(orderNumber, username));
    }
    @PutMapping("/statusChange/{orderNumber}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public String statusChange(@PathVariable String orderNumber, @RequestParam String status){
        return orderService.statusChanged(orderNumber, status);
    }
}
