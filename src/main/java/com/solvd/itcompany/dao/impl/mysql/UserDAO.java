package com.solvd.itcompany.dao.impl.mysql;

import com.solvd.itcompany.dao.IUserDAO;
import com.solvd.itcompany.models.User;
import com.solvd.itcompany.util.AbstractMySQLDB;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO extends AbstractMySQLDB implements IUserDAO {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserDAO.class);

    @Override
    public void save(User user) {
        String sql = "INSERT INTO users (name, email) VALUES (?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, user.getName());
            stmt.setString(2, user.getEmail());
            stmt.executeUpdate();
            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    user.setId(keys.getLong(1));
                }
            }
            LOGGER.info("Saved user: {} (id={})", user.getName(), user.getId());
        } catch (SQLException e) {
            LOGGER.error("Error saving user: {}", user.getName(), e);
        }
    }

    @Override
    public void update(User user) {
        String sql = "UPDATE users SET name = ?, email = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, user.getName());
            stmt.setString(2, user.getEmail());
            stmt.setLong(3, user.getId());
            int rows = stmt.executeUpdate();
            LOGGER.info("Updated {} row(s) for user id={}", rows, user.getId());
        } catch (SQLException e) {
            LOGGER.error("Error updating user id={}", user.getId(), e);
        }
    }

    @Override
    public User getById(Long id) {
        String sql = "SELECT id, name, email FROM users WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            LOGGER.error("Error fetching user id={}", id, e);
        }
        return null;
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM users WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            int rows = stmt.executeUpdate();
            LOGGER.info("Deleted {} row(s) for user id={}", rows, id);
        } catch (SQLException e) {
            LOGGER.error("Error deleting user id={}", id, e);
        }
    }

    @Override
    public List<User> getAll() {
        String sql = "SELECT id, name, email FROM users";
        List<User> users = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                users.add(mapRow(rs));
            }
        } catch (SQLException e) {
            LOGGER.error("Error fetching all users", e);
        }
        return users;
    }

    @Override
    public User findByEmail(String email) {
        String sql = "SELECT id, name, email FROM users WHERE email = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            LOGGER.error("Error finding user by email={}", email, e);
        }
        return null;
    }

    @Override
    public List<User> findByName(String name) {
        String sql = "SELECT id, name, email FROM users WHERE name LIKE ?";
        List<User> users = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + name + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    users.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            LOGGER.error("Error finding users by name={}", name, e);
        }
        return users;
    }

    @Override
    public List<User> findByDepartmentId(Long departmentId) {
        String sql = "SELECT u.id, u.name, u.email " +
                     "FROM users u " +
                     "JOIN user_departments ud ON u.id = ud.user_id " +
                     "WHERE ud.department_id = ?";
        List<User> users = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, departmentId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    users.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            LOGGER.error("Error finding users by departmentId={}", departmentId, e);
        }
        return users;
    }

    @Override
    public List<User> findAssignedToTask(Long taskId) {
        String sql = "SELECT u.id, u.name, u.email " +
                     "FROM users u " +
                     "JOIN task_assignees ta ON u.id = ta.user_id " +
                     "WHERE ta.task_id = ?";
        List<User> users = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, taskId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    users.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            LOGGER.error("Error finding users assigned to taskId={}", taskId, e);
        }
        return users;
    }

    private User mapRow(ResultSet rs) throws SQLException {
        return new User(
                rs.getLong("id"),
                rs.getString("name"),
                rs.getString("email")
        );
    }
}
