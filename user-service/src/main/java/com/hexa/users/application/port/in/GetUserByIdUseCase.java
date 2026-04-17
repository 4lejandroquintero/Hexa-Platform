package com.hexa.users.application.port.in;

import com.hexa.users.domain.model.User;

import java.util.Optional;
import java.util.UUID;

public interface GetUserByIdUseCase {

    Optional<User> getById(UUID id);
}
