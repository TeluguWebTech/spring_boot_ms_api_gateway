package com.grms.product.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class ProductDTO {
    @NotBlank
    private String name;

    @Positive
    private Double price;

    @Positive
    private Integer quantity;
}
