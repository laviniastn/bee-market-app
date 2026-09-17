package com.usermanagement.controller;

import com.usermanagement.hashing.PasswordHash;
import com.usermanagement.model.jpa.Role;
import com.usermanagement.model.jpa.User;
import com.usermanagement.repository.UserRepository;
import com.usermanagement.service.RoleService;
import com.usermanagement.service.UserService;
import com.usermanagement.utils.Utils;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest
public class UserControllerTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    UserController userController;

    @MockBean
    private RoleService roleService;

    @MockBean
    private UserService userService;

    @MockBean
    private UserRepository userRepository;

    @Test
    public void test_userController_getAllUsers() throws Exception {

        MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders
                        .get("/users/all")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();
    }

    @Test
    public void test_userController_getUserById() throws Exception {

        Set<Role> roles = new HashSet<>();
        roles.add(new Role(0,Role.ROLE_STUDENT));

        String passwordEncode = PasswordHash.hashPassword("12345");

        User user = new User("Ana","Pop","student@gmail.com" , passwordEncode, roles);

        given(userService.findById(any())).willReturn(user);

        MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders
                        .get("/users")
                        .param("id","0")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();
    }

    @Test
    public void test_userController_createUser() throws Exception {

        MvcResult mvcResult = mvc.perform(post("/users/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(Utils.postJsonBodyUser)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andReturn();

    }

    @Test
    public void test_userController_updateUser() throws Exception {


        MvcResult mvcResult = mvc.perform(put("/users/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(Utils.putJsonBodyRole)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();
    }
    @Test
    public void test_userController_deleteUserById() throws Exception {

        Set<Role> roles = new HashSet<>();
        roles.add(new Role(0,Role.ROLE_STUDENT));

        String passwordEncode = PasswordHash.hashPassword("12345");

        User user = new User("Ana","Pop","student@gmail.com" , passwordEncode, roles);

        given(userService.findById(any())).willReturn(user);

        MvcResult mvcResult = mvc.perform(delete("/users/delete")
                        .param("id","0"))
                .andExpect(status().isOk())
                .andReturn();
    }

    @Test
    public void test_userController_deleteUserByEmail() throws Exception {

        Set<Role> roles = new HashSet<>();
        roles.add(new Role(0,Role.ROLE_STUDENT));

        String passwordEncode = PasswordHash.hashPassword("12345");

        User user = new User("Ana","Pop","student@gmail.com" , passwordEncode, roles);

        given(userRepository.findByEmail(any())).willReturn(Optional.of(user));


        MvcResult mvcResult = mvc.perform(delete("/users/delete-user")
                        .param("email","student@gmail.com"))
                .andExpect(status().isOk())
                .andReturn();

    }

}
