package com.usermanagement.service;

import com.usermanagement.model.jpa.Role;
import com.usermanagement.service.interfaces.RoleServiceInterface;
import com.usermanagement.exceptions.types.DataNotFoundException;
import com.usermanagement.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoleService implements RoleServiceInterface {

    RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public List<Role> findAll() {
        return roleRepository.findAll();
    }

    @Override
    public Role createRole(Role role) {
        return roleRepository.save(role);
    }

    @Override
    public Role findByName(String name) {
        Optional<Role> roleOptional = roleRepository.findByName(name);

        if (!roleOptional.isPresent()) {
            throw new DataNotFoundException(String.format("Role with name %s cannot be found!", name));
        }

        return roleOptional.get();
    }

    public void deleteRoleById(Integer id){
        Optional<Role> roleOptional = roleRepository.findById(id);

        if (!roleOptional.isPresent()) {
            throw new DataNotFoundException(String.format("Role with id %s cannot be found!", id.toString()));
        }

        roleRepository.deleteById(id);
    }

    public void deleteRoleByName(String name) {
        Optional<Role> roleOptional = roleRepository.findByName(name);

        if (!roleOptional.isPresent()) {
            throw new DataNotFoundException(String.format("Role with name %s cannot be found!", name));
        }

        roleRepository.deleteByName(name);
    }

    @Override
    public Role updateRole( Role updateRole)  {

        Optional<Role> roleOptional = roleRepository.findById(updateRole.getId());

        if (!roleOptional.isPresent()) {
            throw new DataNotFoundException("Role cannot be found!");
        }

        Role role = roleOptional.get();
        role.setRoleName(updateRole.getRoleName());
        return roleRepository.save(role);

    }

}
