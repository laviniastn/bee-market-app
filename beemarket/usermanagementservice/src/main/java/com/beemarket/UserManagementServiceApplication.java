package com.beemarket;

import com.beemarket.model.jpa.Role;
import com.beemarket.service.RoleService;
import com.beemarket.service.UserService;
import com.beemarket.dto.RegistrationDTO;
import com.beemarket.hashing.PasswordHash;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.HashSet;
import java.util.Set;

@SpringBootApplication
public class UserManagementServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserManagementServiceApplication.class, args);
    }

   @Bean
   CommandLineRunner run(UserService userService, RoleService roleService) {
       return args -> {

           Set<Role> roles1 = new HashSet<>();
           roles1.add(new Role(Role.ROLE_CLIENT));

           Set<Role> roles2 = new HashSet<>();
           roles2.add(new Role(Role.ROLE_BEEKEEPER));

           String passwordEncode = PasswordHash.hashPassword("12345");

           userService.createRegistration(new RegistrationDTO("Ana","Pop","client@gmail.com" , passwordEncode), roles1);
           userService.createRegistration(new RegistrationDTO("Lavinia","Stan","beekeeper@gmail.com", passwordEncode), roles2);
       };
   }
}