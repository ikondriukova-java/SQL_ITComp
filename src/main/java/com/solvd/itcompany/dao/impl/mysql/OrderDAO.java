package com.solvd.itcompany.dao.impl.mysql;

import com.solvd.itcompany.dao.IOrderDAO;
import com.solvd.itcompany.models.Order;
import com.solvd.itcompany.util.AbstractMySQLDB;

import java.math.BigDecimal;
import java.util.List;

public class OrderDAO extends AbstractMySQLDB implements IOrderDAO {

    @Override
    public void save(Order entity) {
        // TODO: implement
    }

    @Override
    public void update(Order entity) {
        // TODO: implement
    }

    @Override
    public Order getById(Long id) {
        // TODO: implement
        return null;
    }

    @Override
    public void deleteById(Long id) {
        // TODO: implement
    }

    @Override
    public List<Order> getAll() {
        // TODO: implement
        return List.of();
    }

    @Override
    public List<Order> findByClientId(Long clientId) {
        // TODO: implement
        return List.of();
    }

    @Override
    public List<Order> findByTotalGreaterThan(BigDecimal amount) {
        // TODO: implement
        return List.of();
    }
}
