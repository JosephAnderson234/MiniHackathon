package com.example.minihackathon.order.application;

import com.example.minihackathon.customer.domain.Customer;
import com.example.minihackathon.customer.infrastructure.CustomerRepository;
import com.example.minihackathon.order.domain.OrderService;
import com.example.minihackathon.order.dto.OrderRequestDto;
import com.example.minihackathon.order.infrastructure.OrderRepository;
import com.example.minihackathon.product.domain.Product;
import com.example.minihackathon.product.infrastructure.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class OrderIntegrationTest {
    @Autowired
    private OrderService orderService;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private OrderRepository orderRepository;

    @Test
    void testCreateOrderFlow() {
        Customer customer = new Customer();
        customer.setName("Ana");
        customer.setEmail("ana@mail.com");
        customer.setPhoneNumber("111222333");
        customer = customerRepository.save(customer);
        Product product = new Product();
        product.setName("Libro");
        product.setPrice(20.0);
        product.setStock(10L);
        product = productRepository.save(product);
        OrderRequestDto.Item item = new OrderRequestDto.Item();
        item.setProductId(product.getId());
        item.setQuantity(2);
        OrderRequestDto request = new OrderRequestDto();
        request.setCustomerId(customer.getId());
        request.setItems(Collections.singletonList(item));
        var orderDTO = orderService.createOrder(request);
        assertEquals("Ana", orderDTO.getCustomerName());
        assertEquals(40.0, orderDTO.getTotal());
        assertEquals("CREATED", orderDTO.getStatus());
    }
}

