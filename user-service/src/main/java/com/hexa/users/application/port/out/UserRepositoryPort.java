package com.hexa.users.application.port.out;

import com.hexa.users.domain.model.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepositoryPort {

    User save(User user);

    Optional<User> findById(UUID id);

    boolean existsByEmail(String email);
}
