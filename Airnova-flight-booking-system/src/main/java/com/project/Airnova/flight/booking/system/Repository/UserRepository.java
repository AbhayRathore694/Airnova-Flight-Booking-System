package com.project.Airnova.flight.booking.system.Repository;

import com.project.Airnova.flight.booking.system.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
