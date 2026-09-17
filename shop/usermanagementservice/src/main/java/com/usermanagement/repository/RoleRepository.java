package com.usermanagement.repository;

import com.usermanagement.model.jpa.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Integer> {

    @Query(value = "SELECT r.* FROM roles r WHERE r.role_name= :roleName", nativeQuery = true)
    Optional<Role> findByName(@Param("roleName") String name);

    @Query(value = "DELETE r.* FROM roles r WHERE r.role_name= :roleName", nativeQuery = true)
    Optional<Role> deleteByName(@Param("roleName") String name);
}
