package com.example.minihackathon.order.dto;

import com.example.minihackathon.oderItem.dto.OrderItemResponseDto;
import lombok.Data;

import java.util.List;

@Data
public class OrderDTO {
    private Long id;
    private String customerName;
    private Double total;
    private String status;
    private List<OrderItemResponseDto> orderItems;
}
