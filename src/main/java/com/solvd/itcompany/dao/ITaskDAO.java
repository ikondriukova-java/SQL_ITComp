package com.solvd.itcompany.dao;

import com.solvd.itcompany.models.Task;

import java.util.List;

public interface ITaskDAO extends IBaseDAO<Task> {

    List<Task> findByProjectId(Long projectId);

    List<Task> findByTitle(String title);

    List<Task> findAssignedToUser(Long userId);
}
