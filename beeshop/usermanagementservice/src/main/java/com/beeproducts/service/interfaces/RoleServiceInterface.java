package com.beeproducts.service.interfaces;

import com.beeproducts.model.jpa.Role;
import com.beeproducts.exceptions.types.DataNotFoundException;

import java.util.List;

public interface RoleServiceInterface {

    List<Role> findAll();
    Role createRole(Role user);

    Role findByName(String name) throws DataNotFoundException;

    void deleteRoleById(Integer id) throws DataNotFoundException;

    Role updateRole(Role updateRole) throws DataNotFoundException;
}
