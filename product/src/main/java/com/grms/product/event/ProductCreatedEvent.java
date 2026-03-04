package com.grms.product.event;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class ProductCreatedEvent {

    private Long ProductId;
    private String name;
    private Integer quantity;
}
