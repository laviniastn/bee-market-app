package com.usermanagement.service;

import com.usermanagement.exceptions.types.DataNotFoundException;
import com.usermanagement.model.jpa.Role;
import com.usermanagement.repository.RoleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;

@SpringBootTest
public class RoleServiceTest {

    @MockBean
    private RoleRepository roleRepository;

    @Autowired
    RoleService roleService;

    List<Role> roles = new ArrayList<>();

    Role role;
    @BeforeEach
    public void SetUp() {
        roles.add(new Role(0, Role.ROLE_CLIENT));
        role = new Role(1, Role.ROLE_BEEKEEPER);

    }

    @Test
    public void roleService_findAll() {
        /**
         *  GIVEN
         */

        given(roleRepository.findAll()).willReturn(roles);

        /**
         *  WHEN
         */

        List<Role> actualRoles = roleService.findAll();

        /**
         * THEN
         */
        assertEquals(roles.size(), actualRoles.size());
        assertEquals(roles.get(0).getId(), actualRoles.get(0).getId());
        assertEquals(roles.get(0).getRoleName(), actualRoles.get(0).getRoleName());
    }

    @Test
    public void roleService_create() {
        /**
         *  GIVEN
         */

        given(roleRepository.save(any())).willReturn(role);
        int expectedId = role.getId();

        /**
         *  WHEN
         */

        int actualId = roleService.createRole(role).getId();

        /**
         * THEN
         */

        assertEquals(expectedId, actualId);
    }

    @Test
    public void roleService_update() {
        /**
         *  GIVEN
         */
        Role expectedRole = new Role(0, Role.ROLE_BEEKEEPER);

        given(roleRepository.findById(any())).willReturn(Optional.ofNullable(roles.get(0)));
        given(roleRepository.save(any())).willReturn(expectedRole);

        /**
         *  WHEN
         */

        Role actualRole = roleService.updateRole(expectedRole);

        /**
         * THEN
         */

        assertEquals(expectedRole.getRoleName(), actualRole.getRoleName());
    }
    @Test
    public void roleService_update_throwDataNotFoundException() {
        /**
         *  GIVEN
         */

        given(roleRepository.findById(any())).willReturn(Optional.ofNullable(null));
        String expectedMessage = "Data not found: Role cannot be found!";

        /**
         *  WHEN
         */

        Exception exception = assertThrows(DataNotFoundException.class, () ->
                roleService.updateRole(role));
        String actualMessage = exception.getMessage();

        /**
         * THEN
         */

        assertTrue(actualMessage.contains(expectedMessage));
    }

    @Test
    public void roleService_delete() {
        /**
         *  GIVEN
         */

        given(roleRepository.findById(0)).willReturn(Optional.ofNullable(roles.get(0)));

        /**
         *  WHEN
         */

         roleService.deleteRoleById(roles.get(0).getId());

        /**
         * THEN
                */

        Optional<Role> expectedRole = roleRepository.findByName(roles.get(0).getRoleName());
        assertEquals(Optional.empty(), expectedRole);
    }
}
