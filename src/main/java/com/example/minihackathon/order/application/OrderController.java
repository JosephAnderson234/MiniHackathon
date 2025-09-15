package com.example.minihackathon.order.application;

import com.example.minihackathon.order.domain.OrderService;
import com.example.minihackathon.order.dto.OrderDTO;
import com.example.minihackathon.order.dto.OrderRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping
    public OrderDTO createOrder(@RequestBody OrderRequestDto orderRequestDto) {
        return orderService.createOrder(orderRequestDto);
    }

    @PutMapping("/{id}/pay")
    public OrderDTO payOrder(@PathVariable Long id) {
        return orderService.payOrder(id);
    }

    @PutMapping("/{id}/ship")
    public OrderDTO shipOrder(@PathVariable Long id) {
        return orderService.shipOrder(id);
    }
}
