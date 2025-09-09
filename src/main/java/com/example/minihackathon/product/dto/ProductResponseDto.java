package com.example.minihackathon.product.dto;

import lombok.Data;

@Data
public class ProductResponseDto {
    private Long id;
    private String name;
    private Double price;
    private Long stock;
    private String vendorName;
}
