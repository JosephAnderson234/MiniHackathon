package com.example.minihackathon.customer.application;

import com.example.minihackathon.customer.domain.Customer;
import com.example.minihackathon.customer.domain.CustomerService;
import com.example.minihackathon.customer.infrastructure.CustomerRepository;
import com.example.minihackathon.exception.DuplicateEmailException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.springframework.transaction.annotation.Transactional;
import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
@SpringBootTest
@Transactional
class CustomerTestContainersIT {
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
    private CustomerService customerService;
    @Autowired
    private CustomerRepository customerRepository;

    @Test
    void testDuplicateEmailWithTestcontainers() {
        Customer customer1 = new Customer();
        customer1.setName("Pedro");
        customer1.setEmail("pedro@mail.com");
        customer1.setPhoneNumber("111222333");
        customerService.createCustomer(customer1);
        Customer customer2 = new Customer();
        customer2.setName("Pedro2");
        customer2.setEmail("pedro@mail.com");
        customer2.setPhoneNumber("111222334");
        assertThrows(DuplicateEmailException.class, () -> customerService.createCustomer(customer2));
    }
}

