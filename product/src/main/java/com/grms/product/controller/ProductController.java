package com.grms.product.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.grms.product.dto.ProductDTO;
import com.grms.product.model.Product;
import com.grms.product.service.ProductService;

import java.util.List;


@RestController
@RequestMapping("/products")
@RequiredArgsConstructor

public class ProductController {

    private final ProductService service;

    @PostMapping
    public String CreateProduct(@Valid @RequestBody ProductDTO dto){
        service.createdProduct(dto);
        return "Product created successfully";

    }

    @GetMapping
    public List<Product> getAllProducts(){
        return service.getAllProducts();
    }
}
