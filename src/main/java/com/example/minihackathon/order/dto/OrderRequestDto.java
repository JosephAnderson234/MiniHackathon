package com.example.minihackathon.order.dto;

import com.example.minihackathon.oderItem.dto.OrderItemRequestDto;
import lombok.Data;

import java.util.List;

@Data
public class OrderRequestDto {
    private Long customerId;
    List<OrderItemRequestDto> orderItems;

}
