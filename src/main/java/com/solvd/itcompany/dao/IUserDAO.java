package com.solvd.itcompany.dao;

import com.solvd.itcompany.models.User;

import java.util.List;

public interface IUserDAO extends IBaseDAO<User> {

    User findByEmail(String email);

    List<User> findByName(String name);

    List<User> findByDepartmentId(Long departmentId);

    List<User> findAssignedToTask(Long taskId);
}
