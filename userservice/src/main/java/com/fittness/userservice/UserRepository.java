package com.fittness.userservice;

import com.fittness.userservice.models.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


//is repo k hlp se we  will tlk to database
@Repository
public interface UserRepository extends JpaRepository<User,String> {

    Boolean existsByEmail(String email);

    Boolean existsByKeycloakId(String userId);

    User findByEmail(String email);
}
