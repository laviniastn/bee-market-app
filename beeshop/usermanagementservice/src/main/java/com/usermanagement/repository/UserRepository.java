package com.usermanagement.repository;

import com.usermanagement.model.jpa.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    @Query(value = "SELECT u.* FROM users u WHERE u.user_email= :userEmail", nativeQuery = true)
    Optional<User> findByEmail(@Param("userEmail") String email);
    @Query(value = "DELETE u.* FROM users u WHERE u.user_email= :userEmail", nativeQuery = true)
    Optional<User> deleteByEmail(@Param("userEmail") String email);

    @Query(value = "SELECT u.* FROM users u WHERE u.user_email= :email and u.user_password= :password", nativeQuery = true)
    Optional<User> findByUserEmailAndUserPassword(@Param("email") String userEmail, @Param("password") String userPassword);

}
