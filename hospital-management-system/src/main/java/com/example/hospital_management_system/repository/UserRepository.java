package com.example.hospital_management_system.repository;

import java.util.Optional;
import com.example.hospital_management_system.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}