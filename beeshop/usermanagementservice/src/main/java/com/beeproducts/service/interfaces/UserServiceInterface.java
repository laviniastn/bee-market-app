package com.beeproducts.service.interfaces;

import com.beeproducts.exceptions.types.DataNotFoundException;
import com.beeproducts.model.jpa.User;

import java.util.List;

public interface UserServiceInterface {

    List<User> findAll();
    User createUser(User user);

    User findById(Integer id) throws DataNotFoundException;

    void deleteUserById(Integer id) throws DataNotFoundException;

    User updateUser(User updateUser) throws DataNotFoundException;
}
