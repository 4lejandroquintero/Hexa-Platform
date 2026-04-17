package com.hexa.users.application.port.in;

import com.hexa.users.domain.model.User;

public interface RegisterUserUseCase {

    User register(String email, String displayName);
}
