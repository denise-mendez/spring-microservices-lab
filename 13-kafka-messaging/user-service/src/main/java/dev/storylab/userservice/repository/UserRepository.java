package dev.storylab.userservice.repository;

import dev.storylab.userservice.dto.NotificationContactResponse;
import dev.storylab.userservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);

    Optional<User> findByAccountId(Long accountId);

    boolean existsByUsername(String username);

    boolean existsByAccountId(Long accountId);

    Optional<User> findByEmail(String email);

    boolean  existsByEmail(String email);
}
