package com.usermanagement.service.interfaces;

import com.usermanagement.exceptions.types.DataNotFoundException;
import com.usermanagement.model.jpa.User;

import java.util.List;

public interface UserServiceInterface {

    List<User> findAll();
    User createUser(User user);

    User findById(Integer id) throws DataNotFoundException;

    void deleteUserById(Integer id) throws DataNotFoundException;

    User updateUser(User updateUser) throws DataNotFoundException;
}
