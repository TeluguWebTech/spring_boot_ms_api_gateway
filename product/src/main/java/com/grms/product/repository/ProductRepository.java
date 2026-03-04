package com.grms.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.grms.product.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
