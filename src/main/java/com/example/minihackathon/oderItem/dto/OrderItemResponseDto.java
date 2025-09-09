package com.example.minihackathon.oderItem.dto;

import com.example.minihackathon.product.dto.ProductResponseDto;
import lombok.Data;

@Data
public class OrderItemResponseDto {
    private Long id;
    private ProductResponseDto product;
    private Double totalPrice;
    private Integer quantity;
}
