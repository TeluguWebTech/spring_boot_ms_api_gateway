package com.grms.order.repository;

import com.grms.order.model.Order;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


public interface OrderRepository extends JpaRepository<Order, Long> {

    Optional<Order> findByProductId(Long productId);

}
