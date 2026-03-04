package com.grms.order.event;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class OrderStatusEvent {

    private Long productId;
    private Integer quantity;
    private String status;

}
