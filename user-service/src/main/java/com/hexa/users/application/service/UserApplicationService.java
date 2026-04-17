package com.hexa.users.application.service;

import com.hexa.users.application.port.in.GetUserByIdUseCase;
import com.hexa.users.application.port.in.RegisterUserUseCase;
import com.hexa.users.application.port.out.UserRepositoryPort;
import com.hexa.users.domain.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public class UserApplicationService implements RegisterUserUseCase, GetUserByIdUseCase {

    private final UserRepositoryPort userRepository;

    public UserApplicationService(UserRepositoryPort userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public User register(String email, String displayName) {
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email ya registrado: " + email);
        }
        User user = new User(UUID.randomUUID(), email, displayName);
        return userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> getById(UUID id) {
        return userRepository.findById(id);
    }
}
