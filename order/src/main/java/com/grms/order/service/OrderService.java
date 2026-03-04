package com.grms.order.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.grms.order.dto.OrderRequestDTO;
import com.grms.order.event.OrderCreatedEvent;
import com.grms.order.event.OrderStatusEvent;
import com.grms.order.model.Order;
import com.grms.order.repository.OrderRepository;

import java.util.List;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository repository;
    private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;

    public void placeOrder(OrderRequestDTO dto){

        Order order = new Order();
        order.setProductId(dto.getProductId());
        order.setQuantity(dto.getQuantity());
        order.setStatus("PENDING");

        Order saved = repository.save(order);

        OrderCreatedEvent event =
            new OrderCreatedEvent(
                saved.getProductId(),
                saved.getQuantity()
            );

        kafkaTemplate.send("order-created", event);
    }

    public List<Order> getAllOrders(){
        return repository.findAll();
    }

    @KafkaListener(topics = "order-status", groupId = "order-group")
    public void handleOrderStatus(OrderStatusEvent event){
        Order order = repository.findByProductId(event.getProductId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(event.getStatus());
        repository.save(order);

        System.out.println("Order updated to : " + event.getStatus());
    }
}