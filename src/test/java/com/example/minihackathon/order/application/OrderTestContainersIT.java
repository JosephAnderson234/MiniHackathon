package com.example.minihackathon.order.application;

import com.example.minihackathon.customer.domain.Customer;
import com.example.minihackathon.customer.infrastructure.CustomerRepository;
import com.example.minihackathon.order.domain.OrderService;
import com.example.minihackathon.order.dto.OrderRequestDto;
import com.example.minihackathon.product.domain.Product;
import com.example.minihackathon.product.infrastructure.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.springframework.transaction.annotation.Transactional;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
@SpringBootTest
@Transactional
class OrderTestContainersIT {
    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15.2")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test");

    @DynamicPropertySource
    static void properties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private OrderService orderService;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private ProductRepository productRepository;

    @Test
    void testOrderWithTestcontainers() {
        Customer customer = new Customer();
        customer.setName("Maria");
        customer.setEmail("maria@mail.com");
        customer.setPhoneNumber("555444333");
        customer = customerRepository.save(customer);
        Product product = new Product();
        product.setName("Mouse");
        product.setPrice(50.0);
        product.setStock(5L);
        product = productRepository.save(product);
        OrderRequestDto.Item item = new OrderRequestDto.Item();
        item.setProductId(product.getId());
        item.setQuantity(2);
        OrderRequestDto request = new OrderRequestDto();
        request.setCustomerId(customer.getId());
        request.setItems(Collections.singletonList(item));
        var orderDTO = orderService.createOrder(request);
        assertEquals("Maria", orderDTO.getCustomerName());
        assertEquals(100.0, orderDTO.getTotal());
        assertEquals("CREATED", orderDTO.getStatus());
    }
}
