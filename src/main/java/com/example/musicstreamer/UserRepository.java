package com.example.musicstreamer;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    // Finds a user by their username (this was already here)
    Optional<User> findByUsername(String username);

    // THIS IS THE NEW METHOD THAT FIXES THE ERROR
    // It tells Spring how to find a user by their email address.
    Optional<User> findByEmail(String email);
}