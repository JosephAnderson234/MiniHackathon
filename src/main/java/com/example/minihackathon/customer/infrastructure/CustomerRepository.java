package com.example.minihackathon.customer.infrastructure;

import com.example.minihackathon.customer.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long> {
    Optional<Object> findByEmail(String email);
}
