package com.solvd.itcompany.dao.impl.mysql;

import com.solvd.itcompany.dao.IProjectDAO;
import com.solvd.itcompany.models.Project;
import com.solvd.itcompany.util.AbstractMySQLDB;

import java.util.List;

public class ProjectDAO extends AbstractMySQLDB implements IProjectDAO {

    @Override
    public void save(Project entity) {
        // TODO: implement
    }

    @Override
    public void update(Project entity) {
        // TODO: implement
    }

    @Override
    public Project getById(Long id) {
        // TODO: implement
        return null;
    }

    @Override
    public void deleteById(Long id) {
        // TODO: implement
    }

    @Override
    public List<Project> getAll() {
        // TODO: implement
        return List.of();
    }

    @Override
    public List<Project> findByOwnerId(Long ownerId) {
        // TODO: implement
        return List.of();
    }

    @Override
    public List<Project> findByName(String name) {
        // TODO: implement
        return List.of();
    }
}
