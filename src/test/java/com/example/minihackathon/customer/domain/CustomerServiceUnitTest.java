package com.example.minihackathon.customer.domain;

import com.example.minihackathon.customer.infrastructure.CustomerRepository;
import com.example.minihackathon.exception.DuplicateEmailException;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class CustomerServiceUnitTest {
    @Test
    void testCreateCustomerThrowsDuplicateEmailException() {
        CustomerRepository customerRepo = Mockito.mock(CustomerRepository.class);
        CustomerService service = new CustomerService();
        service.customerRepository = customerRepo;

        Customer existing = new Customer();
        existing.setEmail("test@mail.com");
        Mockito.when(customerRepo.findByEmail("test@mail.com")).thenReturn(Optional.of(existing));

        Customer newCustomer = new Customer();
        newCustomer.setEmail("test@mail.com");

        assertThrows(DuplicateEmailException.class, () -> service.createCustomer(newCustomer));
    }
}

