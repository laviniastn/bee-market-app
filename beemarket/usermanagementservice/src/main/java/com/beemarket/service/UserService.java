package com.beemarket.service;

import com.beemarket.model.jpa.Role;
import com.beemarket.service.interfaces.UserServiceInterface;
import com.beemarket.dto.RegistrationDTO;
import com.beemarket.exceptions.types.DataNotFoundException;
import com.beemarket.model.jpa.User;
import com.beemarket.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class UserService implements UserServiceInterface {
    UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    public User createRegistration(RegistrationDTO request, Set<Role> roles) throws NoSuchAlgorithmException {
        User user = new User(request.firstName(), request.lastName(), request.userEmail(), request.password(), roles);
        createUser(user);
        return user;
    }

    public User findByUserEmailAndUserPassword(String userEmail, String userPassword) throws DataNotFoundException {

        Optional<User> userOptional = userRepository.findByUserEmailAndUserPassword(userEmail, userPassword);

        if (!userOptional.isPresent()) {
            throw new DataNotFoundException( "Email or password is not correct! ");
        }
        return userOptional.get();
    }

    public User findByUserEmail(String userEmail) throws DataNotFoundException {

        Optional<User> userOptional = userRepository.findByUserEmail(userEmail);

        if (!userOptional.isPresent()) {
            throw new DataNotFoundException( "Email is not correct! ");
        }
        return userOptional.get();
    }
    @Override
    public User findById(Integer id) throws DataNotFoundException {
        Optional<User> userOptional = userRepository.findById(id);

        if (!userOptional.isPresent()) {
            throw new DataNotFoundException(String.format("User with id %s cannot be found!", id.toString()));
        }
        return userOptional.get();
    }


    public void deleteUserById(Integer id) throws DataNotFoundException {
        Optional<User> userOptional = userRepository.findById(id);

        if (!userOptional.isPresent()) {
            throw new DataNotFoundException(String.format("User with id %s cannot be found!", id.toString()));
        }

        userRepository.deleteById(id);
    }

    public void deleteUserByEmail(String email) throws DataNotFoundException {
        Optional<User> userOptional = userRepository.findByEmail(email);

        if (!userOptional.isPresent()) {
            throw new DataNotFoundException(String.format("User with email %s cannot be found!", email));
        }

        userRepository.deleteByEmail(email);
    }
    @Override
    public User updateUser(User updateUser) throws DataNotFoundException {
        Optional<User> userOptional = userRepository.findById(updateUser.getId());

        if (!userOptional.isPresent()) {
            throw new DataNotFoundException("User cannot be found!");
        }

        User user = userOptional.get();
        user.setFirstName(updateUser.getFirstName());
        user.setLastName(updateUser.getLastName());
        user.setUserEmail(updateUser.getUserEmail());
        user.setUserPassword(updateUser.getUserPassword());

        return userRepository.save(user);

    }

}
