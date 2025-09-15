package com.example.minihackathon.customer.application;

import com.example.minihackathon.customer.domain.Customer;
import com.example.minihackathon.customer.domain.CustomerService;
import com.example.minihackathon.customer.infrastructure.CustomerRepository;
import com.example.minihackathon.exception.DuplicateEmailException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class CustomerIntegrationTest {
    @Autowired
    private CustomerService customerService;
    @Autowired
    private CustomerRepository customerRepository;

    @Test
    void testCreateCustomerAndDuplicateEmail() {
        Customer customer1 = new Customer();
        customer1.setName("Luis");
        customer1.setEmail("luis@mail.com");
        customer1.setPhoneNumber("999888777");
        customerService.createCustomer(customer1);
        Customer customer2 = new Customer();
        customer2.setName("Luis2");
        customer2.setEmail("luis@mail.com");
        customer2.setPhoneNumber("999888776");
        assertThrows(DuplicateEmailException.class, () -> customerService.createCustomer(customer2));
    }
}

