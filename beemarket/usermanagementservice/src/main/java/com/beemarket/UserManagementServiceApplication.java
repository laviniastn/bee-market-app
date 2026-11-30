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
           Role customerRole =
                   roleService.createRole(new Role(Role.ROLE_CUSTOMER));

           Role beekeeperRole =
                   roleService.createRole(new Role(Role.ROLE_BEEKEEPER));

           Role adminRole =
                   roleService.createRole(new Role(Role.ROLE_ADMIN));


           String passwordEncode = PasswordHash.hashPassword("12345");

           userService.createRegistration(new RegistrationDTO("Ana","Pop","customer@gmail.com" , passwordEncode), Set.of(customerRole));
           userService.createRegistration(new RegistrationDTO("Lavinia","Scurtu","beekeeper@gmail.com", passwordEncode), Set.of(beekeeperRole));
           userService.createRegistration(new RegistrationDTO("Sara","Stan","admin@gmail.com", passwordEncode), Set.of(adminRole));
           userService.createRegistration(new RegistrationDTO("Lidia","Stan","admin1@gmail.com", passwordEncode), Set.of(adminRole));
           userService.createRegistration(new RegistrationDTO("Miriam","Stan","admin2@gmail.com", passwordEncode), Set.of(adminRole));

       };
   }
}