package com.example.minihackathon.customer.domain;

import com.example.minihackathon.customer.infrastructure.CustomerRepository;
import com.example.minihackathon.exception.ResourceNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;

    public Customer createCustomer(Customer customer){
        return customerRepository.save(customer);
    }

    public Customer findById(Long id){
        return customerRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Customer not found"));
    }

}
