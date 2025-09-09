package com.example.minihackathon.order.application;

import com.example.minihackathon.order.domain.Order;
import com.example.minihackathon.order.domain.OrderService;
import com.example.minihackathon.order.dto.OrderDTO;
import com.example.minihackathon.order.dto.OrderRequestDto;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/orders")
@AllArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/")
    public ResponseEntity<OrderDTO> createOrder(@RequestBody OrderRequestDto orderRequestDto) {
        OrderDTO order = orderService.createOrder(orderRequestDto);
        return ResponseEntity.ok(order);
    }

    @PutMapping("/{id}/pay")
    public ResponseEntity<?> payOrder(@PathVariable Long id) {
        orderService.markAsPayed(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/ship")
    public ResponseEntity<?> shipOrder(@PathVariable Long id) {
        orderService.markAsDelivered(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDTO> getOrderById(@PathVariable Long id) {
        Order orderDTO = orderService.findById(id);
        return ResponseEntity.ok(orderService.convertToDto(orderDTO));
    }
}
