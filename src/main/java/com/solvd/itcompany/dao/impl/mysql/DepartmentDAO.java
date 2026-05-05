package com.solvd.itcompany.dao.impl.mysql;

import com.solvd.itcompany.dao.IDepartmentDAO;
import com.solvd.itcompany.models.Department;
import com.solvd.itcompany.util.AbstractMySQLDB;

import java.util.List;

public class DepartmentDAO extends AbstractMySQLDB implements IDepartmentDAO {

    @Override
    public void save(Department entity) {
        // TODO: implement
    }

    @Override
    public void update(Department entity) {
        // TODO: implement
    }

    @Override
    public Department getById(Long id) {
        // TODO: implement
        return null;
    }

    @Override
    public void deleteById(Long id) {
        // TODO: implement
    }

    @Override
    public List<Department> getAll() {
        // TODO: implement
        return List.of();
    }

    @Override
    public Department findByName(String name) {
        // TODO: implement
        return null;
    }

    @Override
    public List<Department> findByUserId(Long userId) {
        // TODO: implement
        return List.of();
    }
}
