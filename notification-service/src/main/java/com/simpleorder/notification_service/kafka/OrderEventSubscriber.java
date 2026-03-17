package com.simpleorder.notification_service.kafka;

import com.simpleorder.notification_service.event.OrderStatusEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderEventSubscriber {
    @KafkaListener(topics="send-order-status", groupId = "notification-group")
    public void subscribe(OrderStatusEvent orderStatusEvent){
        System.out.println("Hello customer!!!");
        switch(orderStatusEvent.status()){
            case "PLACED":
                System.out.println("You order has been placed!");
                break;
            case "SHIPPED":
                System.out.println("Your order has been shipped!");
                break;
            case "OUT_FOR_DELIVERY":
                System.out.println("Your order is out for delivery!");
                break;
            case "DELIVERED":
                System.out.println("Your order has been delivered!");
                break;
            case "CANCELLED":
                System.out.println("Your order has been cancelled!. Sorry for the inconvenience.");
                break;
        }
        System.out.print("Your order number: "+ orderStatusEvent.orderNumber());
        System.out.println("Happy shopping!!!");
    }
}
