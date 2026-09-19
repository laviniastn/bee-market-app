package com.usermanagement.model.request;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Generates getters, setters, toString, equals, and hashCode methods.
@NoArgsConstructor
public class LoginRequest {

    private String userEmail;
    private String userPassword;

    public LoginRequest(String userEmail, String userPassword){
        this.userEmail=userEmail;
        this.userPassword = userPassword;

    }

}
