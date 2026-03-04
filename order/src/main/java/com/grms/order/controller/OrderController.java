package com.grms.order.controller;


import org.springframework.web.bind.annotation.*;

import com.grms.order.dto.OrderRequestDTO;
import com.grms.order.service.OrderService;
import com.grms.order.model.Order;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import java.util.List;


@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    @PostMapping
    public String placeOrder(@Valid @RequestBody OrderRequestDTO dto){
        service.placeOrder(dto);
        return "Order placed successfully";
    }
      @GetMapping
    public List<Order> getAllOrders(){
        return service.getAllOrders();
    }
}
