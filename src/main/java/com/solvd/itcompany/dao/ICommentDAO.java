package com.solvd.itcompany.dao;

import com.solvd.itcompany.models.Comment;

import java.util.List;

public interface ICommentDAO extends IBaseDAO<Comment> {

    List<Comment> findByTaskId(Long taskId);

    List<Comment> findByUserId(Long userId);
}
