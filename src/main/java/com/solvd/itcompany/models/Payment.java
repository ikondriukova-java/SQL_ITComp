package com.solvd.itcompany.models;

import java.math.BigDecimal;

public class Payment {

    private Long id;
    private Long orderId;
    private BigDecimal amount;

    public Payment() {}

    public Payment(Long id, Long orderId, BigDecimal amount) {
        this.id = id;
        this.orderId = orderId;
        this.amount = amount;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    @Override
    public String toString() {
        return "Payment{id=" + id + ", orderId=" + orderId + ", amount=" + amount + "}";
    }
}
