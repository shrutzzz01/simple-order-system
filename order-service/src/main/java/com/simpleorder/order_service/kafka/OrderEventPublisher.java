package com.simpleorder.order_service.kafka;

import com.simpleorder.order_service.event.OrderStatusEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderEventPublisher {
    private final KafkaTemplate<String, OrderStatusEvent> kafkaTemplate;
    public OrderEventPublisher(KafkaTemplate<String, OrderStatusEvent> kafkaTemplate){
        this.kafkaTemplate=kafkaTemplate;
    }
    public void sendOrderStatusEvent(OrderStatusEvent event){
        kafkaTemplate.send("send-order-status", event);
    }
}
