package com.simpleorder.order_service.service;

import com.simpleorder.order_service.DTO.OrderRequest;
import com.simpleorder.order_service.client.ProductClient;
import com.simpleorder.order_service.entity.*;
import com.simpleorder.order_service.event.OrderStatusEvent;
import com.simpleorder.order_service.kafka.OrderEventPublisher;
import com.simpleorder.order_service.repository.OrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductClient productClient;
    private final OrderEventPublisher orderEventPublisher;
    public OrderService(OrderRepository orderRepository, ProductClient productClient, OrderEventPublisher orderEventPublisher) {
        this.orderRepository = orderRepository;
        this.productClient=productClient;
        this.orderEventPublisher=orderEventPublisher;
    }
    public Optional<Order> findByOrderNumber(String orderNumber){
        return orderRepository.findByOrderNumber(orderNumber);
    }

    public Optional<Order> findByOrderNumberAndUsername(String orderNumber, String username){
        return orderRepository.findByOrderNumberAndUsername(orderNumber, username);
    }
    @Transactional
    public String createOrder(OrderRequest orderRequest, String username) throws InterruptedException{
        Order order=new Order();
        order.setOrderNumber("ORD"+ java.util.UUID.randomUUID());
        order.setUsername(username);
        order.setAddress(orderRequest.address());
        BigDecimal total=BigDecimal.ZERO;
        List<OrderItem> items=new ArrayList<>();
        for(int i=0;i<orderRequest.orderItems().size();i++){
            OrderItem item=new OrderItem();
            item.setProductId(orderRequest.orderItems().get(i).productId());
            Integer quantity=productClient.getQuantityById(orderRequest.orderItems().get(i).productId());
            if(quantity<orderRequest.orderItems().get(i).quantity()){
                throw new RuntimeException("Out of Stock!!!");
            }
            item.setQuantity(orderRequest.orderItems().get(i).quantity());
            productClient.updateQuantityById(orderRequest.orderItems().get(i).productId(), item.getQuantity());
            BigDecimal price=productClient.getPriceById(orderRequest.orderItems().get(i).productId());
            item.setProdPrice(price);
            total=total.add(price.multiply(BigDecimal.valueOf(orderRequest.orderItems().get(i).quantity())));
            items.add(item);
        }
        Thread.sleep(2000);
        order.setStatus(Status.PLACED);
        order.setOrderItems(items);
        order.setTotalAmount(total);
        orderRepository.save(order);
        orderEventPublisher.sendOrderStatusEvent(new OrderStatusEvent(order.getOrderNumber(), order.getUsername(), order.getStatus()));
        return order.getOrderNumber();
    }
    public void updateStatusChange(Order order, Status status){
        order.setStatus(status);
        orderEventPublisher.sendOrderStatusEvent(new OrderStatusEvent(order.getOrderNumber(), order.getUsername(), status));
    }
    @Transactional
    public String statusChanged(String orderNumber, String status){
        Order order=orderRepository.findByOrderNumber(orderNumber).orElseThrow(()->new RuntimeException("Order with this Order Number does not exists"));
        updateStatusChange(order, Status.valueOf(status));
        return "Status changed to " + order.getStatus().toString();
    }
    @Transactional
    public String cancelOrder(String orderNumber, String username) throws InterruptedException {
        Order order=orderRepository.findByOrderNumberAndUsername(orderNumber, username).orElseThrow(()->new RuntimeException("Order with this Order Number does not exists"));
        if(order.getStatus() == Status.DELIVERED || order.getStatus() == Status.OUT_FOR_DELIVERY){
            return order.getStatus()+" can't be cancelled!!";
        }
        Thread.sleep(2000);
        updateStatusChange(order, Status.CANCELLED);
        return "Order cancelled! Refund initiated. Can take 3-5 business days to reflect.";
    }
    public List<Order> findByUsername(String userName){
        return orderRepository.findByUsername(userName);
    }
}
