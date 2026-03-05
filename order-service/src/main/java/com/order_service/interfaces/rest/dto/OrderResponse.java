package com.order_service.interfaces.rest.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class OrderResponse {

    private UUID orderId;
    private String productCode;
    private int quantity;
    private BigDecimal totalAmount;
    private String status;
    private Instant createdAt;

    public OrderResponse(UUID orderId,
            String productCode,
            int quantity,
            BigDecimal totalAmount,
            String status,
            Instant createdAt) {
        this.orderId = orderId;
        this.productCode = productCode;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
        this.status = status;
        this.createdAt = createdAt;
    }

    public UUID getOrderId() {
        return orderId;
    }

    public String getProductCode() {
        return productCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
