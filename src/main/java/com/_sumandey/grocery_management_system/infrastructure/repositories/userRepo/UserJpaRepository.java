package com._sumandey.grocery_management_system.infrastructure.repositories.userRepo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UserJpaRepository extends JpaRepository<UserModel, UUID> {
    boolean existsByUsername(String username);
}
