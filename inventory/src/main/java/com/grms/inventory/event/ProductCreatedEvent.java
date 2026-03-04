package com.grms.inventory.event;


import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

public class ProductCreatedEvent {

   private Long productId;
    private String name;
    private Integer quantity;

}
