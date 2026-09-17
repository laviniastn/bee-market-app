package com.usermanagement.service.interfaces;

import com.usermanagement.model.jpa.Role;
import com.usermanagement.exceptions.types.DataNotFoundException;

import java.util.List;

public interface RoleServiceInterface {

    List<Role> findAll();
    Role createRole(Role user);

    Role findByName(String name) throws DataNotFoundException;

    void deleteRoleById(Integer id) throws DataNotFoundException;

    Role updateRole(Role updateRole) throws DataNotFoundException;
}
