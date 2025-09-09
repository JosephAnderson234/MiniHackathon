package com.example.minihackathon.oderItem.domain;

import com.example.minihackathon.oderItem.dto.OrderItemRequestDto;
import com.example.minihackathon.oderItem.dto.OrderItemResponseDto;
import com.example.minihackathon.oderItem.infrastructure.OrderItemRepository;
import com.example.minihackathon.product.domain.Product;
import com.example.minihackathon.product.domain.ProductService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class OrderItemService {

    private final ProductService productService;
    private final OrderItemRepository orderItemRepository;
    private final ModelMapper modelMapper;

    public OrderItemResponseDto convertToDto(OrderItem orderItem) {
        OrderItemResponseDto res = modelMapper.map(orderItem, OrderItemResponseDto.class);
        res.setProduct(productService.convertToDto(orderItem.getProduct()));
        return res;
    }

    public OrderItem convertToEntity(OrderItemRequestDto orderItemRequestDto) {
        OrderItem orderItem = modelMapper.map(orderItemRequestDto, OrderItem.class);
        orderItem.setId(null);

        Product p = productService.findById(orderItemRequestDto.getProductId());
        orderItem.setProduct(p);
        orderItem.setTotalPrice(p.getPrice() * orderItemRequestDto.getQuantity());

        return orderItemRepository.save(orderItem);
    }

    public List<OrderItem> convertToEntityList(List<OrderItemRequestDto> orderItemRequestDtos) {
        return orderItemRequestDtos.stream()
                .map(this::convertToEntity)
                .toList();
    }
}
