package com.example.minihackathon.order.domain;

import com.example.minihackathon.customer.domain.Customer;
import com.example.minihackathon.customer.infrastructure.CustomerRepository;
import com.example.minihackathon.exception.OutOfStockException;
import com.example.minihackathon.order.dto.OrderRequestDto;
import com.example.minihackathon.order.infrastructure.OrderRepository;
import com.example.minihackathon.oderItem.infrastructure.OrderItemRepository;
import com.example.minihackathon.product.domain.Product;
import com.example.minihackathon.product.infrastructure.ProductRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.modelmapper.ModelMapper;
import java.util.Optional;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceUnitTest {
    @Test
    void testCreateOrderThrowsOutOfStockException() {
        CustomerRepository customerRepo = Mockito.mock(CustomerRepository.class);
        ProductRepository productRepo = Mockito.mock(ProductRepository.class);
        OrderRepository orderRepo = Mockito.mock(OrderRepository.class);
        OrderItemRepository orderItemRepo = Mockito.mock(OrderItemRepository.class);
        ModelMapper modelMapper = new ModelMapper();
        OrderService service = new OrderService();
        service.customerRepository = customerRepo;
        service.productRepository = productRepo;
        service.orderRepository = orderRepo;
        service.orderItemRepository = orderItemRepo;
        service.modelMapper = modelMapper;

        Customer customer = new Customer();
        customer.setId(1L);
        Mockito.when(customerRepo.findById(1L)).thenReturn(Optional.of(customer));
        Product product = new Product();
        product.setId(2L);
        product.setName("Test Product");
        product.setStock(1L);
        product.setPrice(10.0);
        Mockito.when(productRepo.findById(2L)).thenReturn(Optional.of(product));

        OrderRequestDto.Item item = new OrderRequestDto.Item();
        item.setProductId(2L);
        item.setQuantity(5);
        OrderRequestDto request = new OrderRequestDto();
        request.setCustomerId(1L);
        request.setItems(Collections.singletonList(item));

        assertThrows(OutOfStockException.class, () -> service.createOrder(request));
    }
}

