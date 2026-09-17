package com.usermanagement.controller;

import com.usermanagement.model.jpa.Role;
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


import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest
public class RoleControllerTest {
    @Autowired
    private MockMvc mvc;

    @Autowired
    RoleController roleController;

    @MockBean
    private RoleService roleService;

    @MockBean
    private UserService userService;

    @Test
    public void test_roleController_getAllRoles() throws Exception {

        MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders
                        .get("/roles/all")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();
    }

    @Test
    public void test_roleController_getRoleByName() throws Exception {

        Role role = new Role(0,"ROLE_STUDENT");

        given(roleService.findByName(any())).willReturn(role);

        MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders
                        .get("/roles")
                        .param("name","ROLE_STUDENT")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();

    }

    @Test
    public void test_roleController_createRole() throws Exception {

        MvcResult mvcResult = mvc.perform(post("/roles/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(Utils.postJsonBodyRole)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andReturn();


    }

    @Test
    public void test_roleController_updateRole() throws Exception {


        MvcResult mvcResult = mvc.perform(put("/roles/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(Utils.putJsonBodyRole)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();
    }

    @Test
    public void test_roleController_deleteRoleById() throws Exception {

        Role role = new Role(0,"ROLE_STUDENT");

        given(roleService.findByName(any())).willReturn(role);

        MvcResult mvcResult = mvc.perform(delete("/roles/delete")
                        .param("id","0"))
                .andExpect(status().isOk())
                .andReturn();

    }
    @Test
    public void test_roleController_deleteRoleByName() throws Exception {

        Role role = new Role(0,"ROLE_STUDENT");

        given(roleService.findByName(any())).willReturn(role);

        MvcResult mvcResult = mvc.perform(delete("/roles/delete-role")
                        .param("name","ROLE_STUDENT"))
                        .andExpect(status().isOk())
                        .andReturn();

    }

}
