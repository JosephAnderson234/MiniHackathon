package com.example.minihackathon.order.domain;

import com.example.minihackathon.customer.domain.Customer;
import com.example.minihackathon.oderItem.domain.OrderItem;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @OneToMany
    private List<OrderItem> orderItems;

    private Double total;

    @Enumerated(EnumType.STRING)
    private Status status;
}
