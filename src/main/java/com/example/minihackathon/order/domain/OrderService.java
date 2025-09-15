package com.example.minihackathon.order.domain;

import com.example.minihackathon.customer.infrastructure.CustomerRepository;
import com.example.minihackathon.customer.domain.Customer;
import com.example.minihackathon.exception.*;
import com.example.minihackathon.order.dto.OrderDTO;
import com.example.minihackathon.order.dto.OrderRequestDto;
import com.example.minihackathon.order.infrastructure.OrderRepository;
import com.example.minihackathon.oderItem.domain.OrderItem;
import com.example.minihackathon.oderItem.infrastructure.OrderItemRepository;
import com.example.minihackathon.product.infrastructure.ProductRepository;
import com.example.minihackathon.product.domain.Product;
import com.example.minihackathon.oderItem.dto.OrderItemDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class OrderService {
    @Autowired
    OrderRepository orderRepository;
    @Autowired
    CustomerRepository customerRepository;
    @Autowired
    ProductRepository productRepository;
    @Autowired
    OrderItemRepository orderItemRepository;
    @Autowired
    ModelMapper modelMapper;

    public OrderDTO createOrder(OrderRequestDto request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException("Cliente no encontrado"));
        List<OrderItem> items = new ArrayList<>();
        double total = 0.0;
        for (OrderRequestDto.Item itemReq : request.getItems()) {
            Product product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new ProductNotFoundException("Producto no encontrado"));
            if (product.getStock() < itemReq.getQuantity()) {
                throw new OutOfStockException("Stock insuficiente para el producto: " + product.getName());
            }
            product.setStock(product.getStock() - itemReq.getQuantity());
            productRepository.save(product);
            double subtotal = product.getPrice() * itemReq.getQuantity();
            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setQuantity(itemReq.getQuantity());
            item.setTotalPrice(subtotal);
            items.add(item);
            total += subtotal;
        }
        Order order = new Order();
        order.setCustomer(customer);
        order.setOrderItems(items);
        order.setTotal(total);
        order.setStatus(Status.CREATED);
        orderRepository.save(order);
        orderItemRepository.saveAll(items);
        return toDTO(order);
    }

    public OrderDTO payOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Pedido no encontrado"));
        if (order.getStatus() != Status.CREATED) {
            throw new IllegalStateException("Solo se puede pagar pedidos en estado CREATED");
        }
        order.setStatus(Status.PAID);
        orderRepository.save(order);
        return toDTO(order);
    }

    public OrderDTO shipOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Pedido no encontrado"));
        if (order.getStatus() != Status.PAID) {
            throw new IllegalStateException("Solo se puede enviar pedidos en estado PAID");
        }
        order.setStatus(Status.SHIPPED);
        orderRepository.save(order);
        return toDTO(order);
    }

    private OrderDTO toDTO(Order order) {
        List<OrderItemDTO> itemDTOs = order.getOrderItems().stream()
                .map(item -> new OrderItemDTO(
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getTotalPrice()))
                .collect(Collectors.toList());
        return new OrderDTO(
                order.getId(),
                order.getCustomer().getName(),
                order.getTotal(),
                order.getStatus().name(),
                itemDTOs
        );
    }
}

