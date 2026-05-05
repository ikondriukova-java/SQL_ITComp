package com.solvd.itcompany.dao.impl.mysql;

import com.solvd.itcompany.dao.IClientDAO;
import com.solvd.itcompany.models.Client;
import com.solvd.itcompany.util.AbstractMySQLDB;

import java.util.List;

public class ClientDAO extends AbstractMySQLDB implements IClientDAO {

    @Override
    public void save(Client entity) {
        // TODO: implement
    }

    @Override
    public void update(Client entity) {
        // TODO: implement
    }

    @Override
    public Client getById(Long id) {
        // TODO: implement
        return null;
    }

    @Override
    public void deleteById(Long id) {
        // TODO: implement
    }

    @Override
    public List<Client> getAll() {
        // TODO: implement
        return List.of();
    }

    @Override
    public List<Client> findByName(String name) {
        // TODO: implement
        return List.of();
    }
}
