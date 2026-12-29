package com.beemarket.service;

import com.beemarket.hashing.PasswordHash;
import com.beemarket.model.jpa.Role;
import com.beemarket.repository.RoleRepository;
import com.beemarket.service.interfaces.UserServiceInterface;
import com.beemarket.dto.RegistrationDTO;
import com.beemarket.exceptions.types.DataNotFoundException;
import com.beemarket.model.jpa.User;
import com.beemarket.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class UserService implements UserServiceInterface {
    UserRepository userRepository;

    RoleRepository roleRepository;

    public UserService(UserRepository userRepository, RoleRepository roleRepository ) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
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
    public User updateUser(User updateUser) throws DataNotFoundException, NoSuchAlgorithmException {
        Optional<User> userOptional = userRepository.findById(updateUser.getId());

        if (!userOptional.isPresent()) {
            throw new DataNotFoundException("User cannot be found!");
        }

        User user = userOptional.get();
        user.setFirstName(updateUser.getFirstName());
        user.setLastName(updateUser.getLastName());
        user.setUserEmail(updateUser.getUserEmail());

        if(updateUser.getRoles()!=null) {
            Optional<Role> role = roleRepository.findByName(updateUser.getRoles().stream().findFirst().get().getRoleName());
            Set<Role> updateRoles = new HashSet<>();
            updateRoles.add(role.get());
            user.setRoles(updateRoles);
        }

        if(updateUser.getUserPassword()!=null) {
            String passwordEncode = PasswordHash.hashPassword(updateUser.getUserPassword());
            user.setUserPassword(passwordEncode);
        }

        return userRepository.save(user);

    }

    @Transactional
    public void uploadUserImage(Integer userId, MultipartFile photo) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (photo == null || photo.isEmpty()) {
            throw new IllegalArgumentException("Photo is required");
        }

        if (photo.getSize() > 5 * 1024 * 1024) {
            throw new IllegalArgumentException(
                    "Maximum image size is 5 MB");
        }

        String contentType = photo.getContentType();

        if (!Set.of("image/jpeg", "image/png").contains(contentType)) {
            throw new IllegalArgumentException(
                    "Only JPEG and PNG images are allowed");
        }

        try {
            BufferedImage image = ImageIO.read(photo.getInputStream());

            if (image == null || image.getWidth() > 5000 ||
                    image.getHeight() > 5000) {
                throw new IllegalArgumentException("Invalid image");
            }

            user.setProfileImage(photo.getBytes());
            user.setProfileImageType(contentType);

            userRepository.save(user);

        } catch (IOException e) {
            throw new RuntimeException("Could not read image", e);
        }
    }

}
