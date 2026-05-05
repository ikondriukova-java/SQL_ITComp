package com.solvd.itcompany.dao;

import com.solvd.itcompany.models.Product;

import java.math.BigDecimal;
import java.util.List;

public interface IProductDAO extends IBaseDAO<Product> {

    List<Product> findByName(String name);

    List<Product> findByPriceLessThan(BigDecimal price);

    List<Product> findByOrderId(Long orderId);
}
