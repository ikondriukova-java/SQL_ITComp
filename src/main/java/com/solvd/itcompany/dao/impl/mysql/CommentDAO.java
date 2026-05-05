package com.solvd.itcompany.dao.impl.mysql;

import com.solvd.itcompany.dao.ICommentDAO;
import com.solvd.itcompany.models.Comment;
import com.solvd.itcompany.util.AbstractMySQLDB;

import java.util.List;

public class CommentDAO extends AbstractMySQLDB implements ICommentDAO {

    @Override
    public void save(Comment entity) {
        // TODO: implement
    }

    @Override
    public void update(Comment entity) {
        // TODO: implement
    }

    @Override
    public Comment getById(Long id) {
        // TODO: implement
        return null;
    }

    @Override
    public void deleteById(Long id) {
        // TODO: implement
    }

    @Override
    public List<Comment> getAll() {
        // TODO: implement
        return List.of();
    }

    @Override
    public List<Comment> findByTaskId(Long taskId) {
        // TODO: implement
        return List.of();
    }

    @Override
    public List<Comment> findByUserId(Long userId) {
        // TODO: implement
        return List.of();
    }
}
