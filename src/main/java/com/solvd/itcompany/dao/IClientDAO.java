package com.solvd.itcompany.dao;

import com.solvd.itcompany.models.Client;

import java.util.List;

public interface IClientDAO extends IBaseDAO<Client> {

    List<Client> findByName(String name);
}
