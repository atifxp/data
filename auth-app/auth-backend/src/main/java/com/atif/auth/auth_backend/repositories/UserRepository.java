package com.atif.auth.auth_backend.repositories;

import com.atif.auth.auth_backend.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findMyEmail(String email);
    boolean existsByEmail(String email);
}
