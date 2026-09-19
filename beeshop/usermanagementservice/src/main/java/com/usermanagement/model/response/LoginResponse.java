package com.usermanagement.model.response;

import com.usermanagement.model.jpa.User;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;

@Data // Generates getters, setters, toString, equals, and hashCode methods.
@NoArgsConstructor
public class LoginResponse {
    private Integer id;

    private Collection<String> roles;

    public LoginResponse(User user){
        this.id = user.getId();
        this.roles = user.getRoles().stream().map(role -> role.getRoleName()).toList();
    }
}
