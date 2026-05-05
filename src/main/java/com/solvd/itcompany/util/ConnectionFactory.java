package com.solvd.itcompany.util;

import com.solvd.itcompany.dao.*;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.Reader;

public class ConnectionFactory {

    private static SqlSessionFactory factory;

    static {
        Reader reader = null;
        try {
            reader = Resources.getResourceAsReader("mybatis-config.xml");
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
        factory = new SqlSessionFactoryBuilder().build(reader);
    }

    public static SqlSessionFactory getSqlSessionFactory() {
        return factory;
    }

    public static IUserDAO getUserMapper(SqlSession session) {
        return session.getMapper(IUserDAO.class);
    }

    public static IProfileDAO getProfileMapper(SqlSession session) {
        return session.getMapper(IProfileDAO.class);
    }

    public static IDepartmentDAO getDepartmentMapper(SqlSession session) {
        return session.getMapper(IDepartmentDAO.class);
    }

    public static IProjectDAO getProjectMapper(SqlSession session) {
        return session.getMapper(IProjectDAO.class);
    }

    public static ITaskDAO getTaskMapper(SqlSession session) {
        return session.getMapper(ITaskDAO.class);
    }

    public static ICommentDAO getCommentMapper(SqlSession session) {
        return session.getMapper(ICommentDAO.class);
    }

    public static IClientDAO getClientMapper(SqlSession session) {
        return session.getMapper(IClientDAO.class);
    }

    public static IOrderDAO getOrderMapper(SqlSession session) {
        return session.getMapper(IOrderDAO.class);
    }

    public static IPaymentDAO getPaymentMapper(SqlSession session) {
        return session.getMapper(IPaymentDAO.class);
    }

    public static IProductDAO getProductMapper(SqlSession session) {
        return session.getMapper(IProductDAO.class);
    }
}
