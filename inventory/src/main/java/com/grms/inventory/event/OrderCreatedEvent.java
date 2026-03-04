package com.grms.inventory.event;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderCreatedEvent {

    private Long productId;
    private Integer quantity;
}