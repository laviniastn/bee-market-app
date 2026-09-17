package com.usermanagement.model.jpa;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="roles")
@Data // Generates getters, setters, toString, equals, and hashCode methods.
@NoArgsConstructor // Generates a no-args constructor.
@AllArgsConstructor // Generates a constructor with all arguments.
public class Role {

    public static final String ROLE_CLIENT = "ROLE_CLIENT";
    public static final String ROLE_BEEKEEPER = "ROLE_BEEKEEPER";
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String roleName;

//    @ManyToMany(mappedBy = "roles")
//    private Set<User> users = new HashSet<>();

    public Role(Integer id) {
        this.id = id;
    }

    public Role( String roleName){
        this.roleName=roleName;
    }
}
