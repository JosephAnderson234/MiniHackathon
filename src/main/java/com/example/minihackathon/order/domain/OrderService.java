package com.example.minihackathon.order.domain;

import com.example.minihackathon.customer.domain.CustomerService;
import com.example.minihackathon.exception.ResourceNotFoundException;
import com.example.minihackathon.oderItem.domain.OrderItem;
import com.example.minihackathon.oderItem.domain.OrderItemService;
import com.example.minihackathon.order.dto.OrderDTO;
import com.example.minihackathon.order.dto.OrderRequestDto;
import com.example.minihackathon.order.infrastructure.OrderRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final CustomerService customerService;
    private final OrderItemService orderItemService;
    private final ModelMapper modelMapper;

    public Order convertToEntity(OrderRequestDto orderRequestDto){
        Order order = modelMapper.map(orderRequestDto, Order.class);
        List<OrderItem> listaDeitemsDeOrder = orderItemService.convertToEntityList(orderRequestDto.getOrderItems());
        order.setId(null);
        order.setStatus(Status.CREATED);
        order.setOrderItems(
                listaDeitemsDeOrder
        );
        order.setCustomer(customerService.findById(orderRequestDto.getCustomerId()));
        order.setTotal(
                listaDeitemsDeOrder.stream()
                        .mapToDouble(OrderItem::getTotalPrice)
                        .sum()
        );
        return orderRepository.save(order);
    }

    public OrderDTO convertToDto(Order order){
        OrderDTO orderDTO = modelMapper.map(order, OrderDTO.class);
        orderDTO.setOrderItems(
                order.getOrderItems().stream()
                        .map(orderItemService::convertToDto)
                        .toList()
        );
        orderDTO.setCustomerName(order.getCustomer().getName());
        return orderDTO;
    }

    public OrderDTO createOrder(OrderRequestDto orderRequestDto){
        Order order = convertToEntity(orderRequestDto);
        return convertToDto(order);
    }

    public Order findById(Long id){
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }

    public void markAsDelivered(Long id){
        Order order = findById(id);
        order.setStatus(Status.SHIPPED);
        orderRepository.save(order);
    }

    public void markAsPayed(Long id){
        Order order = findById(id);
        order.setStatus(Status.PAID);
        orderRepository.save(order);
    }

}
