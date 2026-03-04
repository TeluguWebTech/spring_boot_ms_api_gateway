package com.grms.inventory.service;


import com.grms.inventory.event.OrderCreatedEvent;
import com.grms.inventory.event.OrderStatusEvent;
import com.grms.inventory.event.ProductCreatedEvent;
import com.grms.inventory.model.Inventory;
import com.grms.inventory.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository repository;
    private final KafkaTemplate<String, OrderStatusEvent> kafkaTemplate;

    @KafkaListener(topics = "product-created", groupId = "inventory-group")
    public void handleProductCreated(ProductCreatedEvent event) {

        if (repository.existsById(event.getProductId())) {
            return;
        }

        Inventory inventory = new Inventory();
        inventory.setProductId(event.getProductId());
        inventory.setQuantity(event.getQuantity());

        repository.save(inventory);
    }

    @KafkaListener(topics = "order-created", groupId = "inventory-group")
    public void handleOrderCreated(OrderCreatedEvent event) {

        Inventory inventory = repository.findById(event.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        OrderStatusEvent statusEvent;

        if (inventory.getQuantity() < event.getQuantity()) {

            statusEvent = new OrderStatusEvent(
                    event.getProductId(),
                    event.getQuantity(),
                    "FAILED"
            );

        } else {

            inventory.setQuantity(
                    inventory.getQuantity() - event.getQuantity()
            );

            repository.save(inventory);

            statusEvent = new OrderStatusEvent(
                    event.getProductId(),
                    event.getQuantity(),
                    "SUCCESS"
            );
        }

        kafkaTemplate.send("order-status", statusEvent);
    }
}