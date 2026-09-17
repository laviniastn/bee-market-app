package com.usermanagement.controller;


import com.usermanagement.model.jpa.User;
import com.usermanagement.model.request.LoginRequest;
import com.usermanagement.model.response.LoginResponse;
import com.usermanagement.service.UserService;
import com.usermanagement.exceptions.types.InvalidDataException;
import com.usermanagement.hashing.PasswordHash;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping(value = "/auth")
public class AuthController {
    private static final Logger logger = Logger.getLogger(AuthController.class);
    private final UserService userService;
    @Autowired
    public AuthController(UserService userService) {
        logger.setLevel(Level.DEBUG);
        this.userService = userService;
    }

    /**
     * Login user
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/login", produces = { MediaType.APPLICATION_JSON_VALUE })
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE
            ))
    @Operation(
            summary="Login User", // heading for the API METHOD
            description = "This  API is used to login"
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
    public ResponseEntity<LoginResponse> loginUser(@RequestBody LoginRequest request) throws Exception {
        logger.debug("AuthController.loginUser(): {}");

        try {
            if (request.getUserEmail() == null || request.getUserPassword() == null) {
                throw new InvalidDataException("Email and password are required! ");
            }
            String passwordEncode = PasswordHash.hashPassword(request.getUserPassword());
            request.setUserPassword(passwordEncode);

            User loginUser = userService.findByUserEmailAndUserPassword(request.getUserEmail(), request.getUserPassword());

            return ResponseEntity.status(HttpStatus.OK).body(new LoginResponse(loginUser));
        }catch (Exception ex){
            logger.error("AuthController.loginUser(): {}, "+ ex.getMessage());
            throw ex;
        }

    }
}
