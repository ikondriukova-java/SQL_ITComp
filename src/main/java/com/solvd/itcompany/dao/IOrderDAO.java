package com.solvd.itcompany.dao;

import com.solvd.itcompany.models.Order;

import java.math.BigDecimal;
import java.util.List;

public interface IOrderDAO extends IBaseDAO<Order> {

    List<Order> findByClientId(Long clientId);

    List<Order> findByTotalGreaterThan(BigDecimal amount);
}
