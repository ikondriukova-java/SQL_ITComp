package com.solvd.itcompany.dao.impl.mysql;

import com.solvd.itcompany.dao.ITaskDAO;
import com.solvd.itcompany.models.Task;
import com.solvd.itcompany.util.AbstractMySQLDB;

import java.util.List;

public class TaskDAO extends AbstractMySQLDB implements ITaskDAO {

    @Override
    public void save(Task entity) {
        // TODO: implement
    }

    @Override
    public void update(Task entity) {
        // TODO: implement
    }

    @Override
    public Task getById(Long id) {
        // TODO: implement
        return null;
    }

    @Override
    public void deleteById(Long id) {
        // TODO: implement
    }

    @Override
    public List<Task> getAll() {
        // TODO: implement
        return List.of();
    }

    @Override
    public List<Task> findByProjectId(Long projectId) {
        // TODO: implement
        return List.of();
    }

    @Override
    public List<Task> findByTitle(String title) {
        // TODO: implement
        return List.of();
    }

    @Override
    public List<Task> findAssignedToUser(Long userId) {
        // TODO: implement
        return List.of();
    }
}
