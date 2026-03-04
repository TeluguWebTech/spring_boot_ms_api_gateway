package com.grms.inventory.event;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

public class OrderStatusEvent {

    private Long productId;
    private Integer quantity;
    private String status;

}
