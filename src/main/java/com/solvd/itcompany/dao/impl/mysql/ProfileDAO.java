package com.solvd.itcompany.dao.impl.mysql;

import com.solvd.itcompany.dao.IProfileDAO;
import com.solvd.itcompany.models.Profile;
import com.solvd.itcompany.util.AbstractMySQLDB;

import java.util.List;

public class ProfileDAO extends AbstractMySQLDB implements IProfileDAO {

    @Override
    public void save(Profile entity) {
        // TODO: implement
    }

    @Override
    public void update(Profile entity) {
        // TODO: implement
    }

    @Override
    public Profile getById(Long id) {
        // TODO: implement
        return null;
    }

    @Override
    public void deleteById(Long id) {
        // TODO: implement
    }

    @Override
    public List<Profile> getAll() {
        // TODO: implement
        return List.of();
    }

    @Override
    public Profile findByUserId(Long userId) {
        // TODO: implement
        return null;
    }

    @Override
    public Profile findByPhone(String phone) {
        // TODO: implement
        return null;
    }
}
