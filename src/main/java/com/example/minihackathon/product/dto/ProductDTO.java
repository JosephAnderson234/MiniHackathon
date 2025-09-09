package com.example.minihackathon.product.dto;

import lombok.Data;

@Data
public class ProductDTO {
    private String name;
    private Double price;
    private Long stock;
    private Long vendorId;
}
