package com.beemarket.service.interfaces;

import com.beemarket.exceptions.types.DataNotFoundException;
import com.beemarket.model.jpa.User;

import java.security.NoSuchAlgorithmException;
import java.util.List;

public interface UserServiceInterface {

    List<User> findAll();
    User createUser(User user);

    User findById(Integer id) throws DataNotFoundException;

    void deleteUserById(Integer id) throws DataNotFoundException;

    User updateUser(User updateUser) throws DataNotFoundException, NoSuchAlgorithmException;
}
