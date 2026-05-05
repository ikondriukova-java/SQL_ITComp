package com.solvd.itcompany.dao.impl.mysql;

import com.solvd.itcompany.dao.IProductDAO;
import com.solvd.itcompany.models.Product;
import com.solvd.itcompany.util.AbstractMySQLDB;

import java.math.BigDecimal;
import java.util.List;

public class ProductDAO extends AbstractMySQLDB implements IProductDAO {

    @Override
    public void save(Product entity) {
        // TODO: implement
    }

    @Override
    public void update(Product entity) {
        // TODO: implement
    }

    @Override
    public Product getById(Long id) {
        // TODO: implement
        return null;
    }

    @Override
    public void deleteById(Long id) {
        // TODO: implement
    }

    @Override
    public List<Product> getAll() {
        // TODO: implement
        return List.of();
    }

    @Override
    public List<Product> findByName(String name) {
        // TODO: implement
        return List.of();
    }

    @Override
    public List<Product> findByPriceLessThan(BigDecimal price) {
        // TODO: implement
        return List.of();
    }

    @Override
    public List<Product> findByOrderId(Long orderId) {
        // TODO: implement
        return List.of();
    }
}
