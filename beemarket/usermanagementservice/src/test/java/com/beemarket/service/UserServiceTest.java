package com.beemarket.service;

import com.beemarket.exceptions.types.DataNotFoundException;
import com.beemarket.model.jpa.Role;
import com.beemarket.model.jpa.User;
import com.beemarket.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.security.NoSuchAlgorithmException;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;

@SpringBootTest
public class UserServiceTest {

    @MockBean
    private UserRepository userRepository;

    @Autowired
    UserService userService;

    List<User> users = new ArrayList<>();

    User user;

    Set<Role> roles = new HashSet<>();
    @BeforeEach
    public void SetUp() {
        Role role = new Role(1, Role.ROLE_BEEKEEPER);
        roles.add(role);
        users.add(new User(0,"Lavinia","Stan", "beekeeper@gmail.com","12345", roles));
        user= new User(1,"Ana","Pop", "client@gmail.com","12345", roles);

    }

    @Test
    public void userService_findAll() {
        /**
         *  GIVEN
         */

        given(userRepository.findAll()).willReturn(users);

        /**
         *  WHEN
         */

        List<User> actualUsers = userService.findAll();

        /**
         * THEN
         */
        assertEquals(users.size(), actualUsers.size());
        assertEquals(users.get(0).getId(), actualUsers.get(0).getId());
        assertEquals(users.get(0).getFirstName(), actualUsers.get(0).getFirstName());
    }
    @Test
    public void userService_create() {
        /**
         *  GIVEN
         */

        given(userRepository.save(any())).willReturn(user);
        int expectedId = user.getId();

        /**
         *  WHEN
         */

        int actualId = userService.createUser(user).getId();

        /**
         * THEN
         */

        assertEquals(expectedId, actualId);
    }

    @Test
    public void userService_update() throws NoSuchAlgorithmException {
        /**
         *  GIVEN
         */
        Role expectedRole = new Role(1, Role.ROLE_CUSTOMER);
        Set<Role> expectedRoles = new HashSet<>();
        expectedRoles.add(expectedRole);
        User expectedUser= new User(1,"Ana","Pop", "client@gmail.com","12345", expectedRoles);
        given(userRepository.findById(any())).willReturn(Optional.ofNullable(user));
        given(userRepository.save(any())).willReturn(expectedUser);

        /**
         *  WHEN
         */

        User actualUser = userService.updateUser(expectedUser);

        /**
         * THEN
         */

        assertEquals(expectedUser.getUserEmail(), actualUser.getUserEmail());
    }

    @Test
    public void userService_update_throwDataNotFoundException() {
        /**
         *  GIVEN
         */

        given(userRepository.findById(any())).willReturn(Optional.ofNullable(null));
        String expectedMessage = "Data not found: User cannot be found!";

        /**
         *  WHEN
         */

        Exception exception = assertThrows(DataNotFoundException.class, () ->
                userService.updateUser(user));
        String actualMessage = exception.getMessage();

        /**
         * THEN
         */

        assertTrue(actualMessage.contains(expectedMessage));
    }

    @Test
    public void userService_delete() {
        /**
         *  GIVEN
         */

        given(userRepository.findById(0)).willReturn(Optional.ofNullable(users.get(0)));

        /**
         *  WHEN
         */

        userService.deleteUserById(users.get(0).getId());

        /**
         * THEN
         */

        Optional<User> actualUser = userRepository.findByEmail(users.get(0).getUserEmail());
        assertEquals(Optional.empty(), actualUser);
    }

}
