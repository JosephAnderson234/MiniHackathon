package com.example.minihackathon.oderItem.dto;

public class OrderItemDTO {
    private String productName;
    private Integer quantity;
    private Double subtotal;

    public OrderItemDTO() {}

    public OrderItemDTO(String productName, Integer quantity, Double subtotal) {
        this.productName = productName;
        this.quantity = quantity;
        this.subtotal = subtotal;
    }

    // Getters y setters
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public Double getSubtotal() { return subtotal; }
    public void setSubtotal(Double subtotal) { this.subtotal = subtotal; }
}
