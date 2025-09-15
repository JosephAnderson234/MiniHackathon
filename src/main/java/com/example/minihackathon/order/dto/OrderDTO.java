package com.example.minihackathon.order.dto;

import java.util.List;
import com.example.minihackathon.oderItem.dto.OrderItemDTO;

public class OrderDTO {
    private Long id;
    private String customerName;
    private Double total;
    private String status;
    private List<OrderItemDTO> items;

    public OrderDTO() {}

    public OrderDTO(Long id, String customerName, Double total, String status, List<OrderItemDTO> items) {
        this.id = id;
        this.customerName = customerName;
        this.total = total;
        this.status = status;
        this.items = items;
    }

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public List<OrderItemDTO> getItems() { return items; }
    public void setItems(List<OrderItemDTO> items) { this.items = items; }
}
