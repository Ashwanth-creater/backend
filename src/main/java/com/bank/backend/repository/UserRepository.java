package com.bank.backend.repository;

import com.bank.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by username (custom method)
    User findByUsername(String username);

    // Find user by email (custom method)
    User findByEmail(String email);
}