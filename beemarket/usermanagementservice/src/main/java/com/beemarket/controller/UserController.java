package com.beemarket.controller;

import com.beemarket.model.jpa.User;
import com.beemarket.service.UserService;
import com.beemarket.exceptions.types.DataNotFoundException;
import com.beemarket.exceptions.types.InvalidParamException;
import com.beemarket.hashing.PasswordHash;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/users")
public class UserController {

    private static final Logger logger = Logger.getLogger(UserController.class);

    private UserService userService;

    public UserController(UserService userService) {
        logger.setLevel(Level.DEBUG);
        this.userService = userService;
    }

    /**
     * CREATE User endpoint
     * @param user
     * @return
     * @throws NoSuchAlgorithmException
     */
    @PostMapping(value = "/create")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE
            ))
    @Operation(
            summary="Create User", // heading for the API METHOD
            description = "This  API is used to create a new user"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ok",
                    content = { @Content(mediaType = "application/json" )}),
            @ApiResponse(responseCode = "400", description = "Bad request",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "401", description = "Not authorized",
                    content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "404", description = "Not found",
                    content = { @Content(mediaType = "application/json")})
    })
    public ResponseEntity<User> createUser(@RequestBody User user) throws NoSuchAlgorithmException {
        logger.debug("UserController.createUser(): {}");
        try {
        String passwordEncode = PasswordHash.hashPassword(user.getUserPassword());
        user.setUserPassword(passwordEncode);
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(user));
        }catch (Exception ex){
            logger.error("UserController.createUser(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

    /**
     * READ: GET all users
     * @return
     */
    @GetMapping(value = "/all")
    @Operation(
            summary="Get all users", // heading for the API METHOD
            description = "This  API is used to get all users"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ok",
                    content = { @Content(mediaType = "application/json" )}),
            @ApiResponse(responseCode = "400", description = "Bad request",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "401", description = "Not authorized",
                    content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "404", description = "Not found",
                    content = { @Content(mediaType = "application/json")})
    })
    public ResponseEntity<List<User>> getAllUsers() {
        logger.debug("UserController.getAllUsers(): {}");
        try {
        return ResponseEntity.status(HttpStatus.OK).body(userService.findAll());
        }catch (Exception ex){
            logger.error("UserController.getAllUsers(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

    /**
     * READ: Get user by id
     * @param id
     * @return
     */
    @GetMapping
    @Operation(
            summary="Get user by id", // heading for the API METHOD
            description = "This  API is used to get user by id"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ok",
                    content = { @Content(mediaType = "application/json" )}),
            @ApiResponse(responseCode = "400", description = "Bad request",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "401", description = "Not authorized",
                    content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "404", description = "Not found",
                    content = { @Content(mediaType = "application/json")})
    })
    public ResponseEntity<User> getUserById(@RequestParam(name="id",required = true) Optional<Integer> id) throws DataNotFoundException {
        logger.debug("UserController.getUserById(): {}");
        try {

            if (!id.isPresent()) {
                throw new InvalidParamException("id", null);
            }
        return ResponseEntity.status(HttpStatus.OK).body(userService.findById(id.get()));
        }catch (Exception ex){
            logger.error("UserController.getUserById(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

    /**
     * READ: Get user by email
     * @param email
     * @return
     */
    @GetMapping(value = "/find")
    @Operation(
            summary="Get user by email", // heading for the API METHOD
            description = "This  API is used to get user by id"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ok",
                    content = { @Content(mediaType = "application/json" )}),
            @ApiResponse(responseCode = "400", description = "Bad request",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "401", description = "Not authorized",
                    content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "404", description = "Not found",
                    content = { @Content(mediaType = "application/json")})
    })
    public ResponseEntity<User> getUserByEmail(@RequestParam(name="email",required = true) Optional<String> email) throws DataNotFoundException {
        logger.debug("UserController.getUserByEmail(): {}");
        try {

            if (!email.isPresent()) {
                throw new InvalidParamException("email", null);
            }
            return ResponseEntity.status(HttpStatus.OK).body(userService.findByUserEmail(email.get()));
        }catch (Exception ex){
            logger.error("UserController.getUserByEmail(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

    /**
     * UPDATE user
     * @param updatedUser
     * @return
     */
    @PutMapping(value = "/update")
    @Operation(
            summary="Update User", // heading for the API METHOD
            description = "This  API is used to update a user"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ok",
                    content = { @Content(mediaType = "application/json" )}),
            @ApiResponse(responseCode = "400", description = "Bad request",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "401", description = "Not authorized",
                    content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "404", description = "Not found",
                    content = { @Content(mediaType = "application/json")})
    })
    public ResponseEntity<User> updateUser(@RequestBody User updatedUser) throws DataNotFoundException, NoSuchAlgorithmException {
        logger.debug("UserController.updateUser(): {}");
        try {
        return ResponseEntity.status(HttpStatus.OK).body(userService.updateUser( updatedUser));
        }catch (Exception ex){
            logger.error("UserController.updateUser(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

    /**
     * DELETE User by Id
     * @param id
     * @return
     */
    @DeleteMapping(value = "/delete")
    @Operation(
            summary="Delete User by Id", // heading for the API METHOD
            description = "This  API is used to delete user by"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ok",
                    content = { @Content(mediaType = "application/json" )}),
            @ApiResponse(responseCode = "400", description = "Bad request",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "401", description = "Not authorized",
                    content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "404", description = "Not found",
                    content = { @Content(mediaType = "application/json")})
    })
    public ResponseEntity<String> deleteUser(@RequestParam("id") Optional<Integer> id) throws DataNotFoundException {
        logger.debug("UserController.deleteUser(): {}");
        try {
        if (!id.isPresent()) {
            throw new InvalidParamException("id", null);
        }
        userService.deleteUserById(id.get());
        return ResponseEntity.status(HttpStatus.OK).body(null);
        }catch (Exception ex){
            logger.error("UserController.deleteUser(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

    @DeleteMapping(value = "/delete-user")
    @Operation(
            summary="Delete User by email", // heading for the API METHOD
            description = "This  API is used to delete user by email."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ok",
                    content = { @Content(mediaType = "application/json" )}),
            @ApiResponse(responseCode = "400", description = "Bad request",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "401", description = "Not authorized",
                    content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "404", description = "Not found",
                    content = { @Content(mediaType = "application/json")})
    })
    public ResponseEntity<String> deleteUserByEmail(@RequestParam("email") Optional<String> email) throws DataNotFoundException {
        logger.debug("UserController.deleteUserByEmail(): {}");
        try {
            if (!email.isPresent()) {
                throw new InvalidParamException("email", null);
            }
            userService.deleteUserByEmail(email.get());
            return ResponseEntity.status(HttpStatus.OK).body("User deleted successfully!");
        }catch (Exception ex){
            logger.error("UserController.deleteUserByEmail(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

    @PutMapping(
            value = "/{userId}/photo",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<Void> uploadUserImage(
            @PathVariable Integer userId,
            @RequestParam("photo") MultipartFile photo) {

        userService.uploadUserImage(userId, photo);

        return ResponseEntity.ok().build();
    }

    @GetMapping("/{userId}/photo")
    public ResponseEntity<byte[]> getUserImage(
            @PathVariable Integer userId) {

        User user = userService.findById(userId);

        if (user.getProfileImage() == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(
                        user.getProfileImageType()))
                .body(user.getProfileImage());
    }

}
