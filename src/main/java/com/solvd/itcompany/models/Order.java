package com.solvd.itcompany.models;

import java.math.BigDecimal;

public class Order {

    private Long id;
    private Long clientId;
    private BigDecimal total;

    public Order() {}

    public Order(Long id, Long clientId, BigDecimal total) {
        this.id = id;
        this.clientId = clientId;
        this.total = total;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    @Override
    public String toString() {
        return "Order{id=" + id + ", clientId=" + clientId + ", total=" + total + "}";
    }
}
