package com.evsystem.userservice.repository;

import com.evsystem.userservice.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByEmailId(String emailId);

    boolean existsByEmailId(String emailId);
}
