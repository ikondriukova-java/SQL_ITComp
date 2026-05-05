package com.solvd.itcompany.dao;

import com.solvd.itcompany.models.Department;

import java.util.List;

public interface IDepartmentDAO extends IBaseDAO<Department> {

    Department findByName(String name);

    List<Department> findByUserId(Long userId);
}
