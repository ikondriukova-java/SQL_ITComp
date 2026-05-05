package com.solvd.itcompany.dao;

import com.solvd.itcompany.models.Project;

import java.util.List;

public interface IProjectDAO extends IBaseDAO<Project> {

    List<Project> findByOwnerId(Long ownerId);

    List<Project> findByName(String name);
}
