package com.solvd.itcompany.dao;

import com.solvd.itcompany.models.Profile;

public interface IProfileDAO extends IBaseDAO<Profile> {

    Profile findByUserId(Long userId);

    Profile findByPhone(String phone);
}
