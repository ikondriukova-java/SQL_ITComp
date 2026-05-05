package com.solvd.itcompany.dao;

import java.util.List;

public interface IBaseDAO<T> {

    void save(T entity);

    void update(T entity);

    T getById(Long id);

    void deleteById(Long id);

    List<T> getAll();
}
