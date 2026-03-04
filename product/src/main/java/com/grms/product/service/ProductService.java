package com.grms.product.service;


import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.grms.product.dto.ProductDTO;
import com.grms.product.event.ProductCreatedEvent;
import com.grms.product.model.Product;
import com.grms.product.repository.ProductRepository;

import java.util.List;

@Service
@RequiredArgsConstructor

public class ProductService {

    private  final ProductRepository repository;
    private final KafkaTemplate<String, ProductCreatedEvent> KafkaTemplate;

    public void createdProduct(ProductDTO dto) {

        Product product = new Product();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());

        Product saved = repository.save(product);

        ProductCreatedEvent event =
                new ProductCreatedEvent(
                        saved.getId(),
                        saved.getName(),
                        dto.getQuantity()

                );

        KafkaTemplate.send("product-created", event);
    }

    public List<Product> getAllProducts(){
        return  repository.findAll();
    }
}
