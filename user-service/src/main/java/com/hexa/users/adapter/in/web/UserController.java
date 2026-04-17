package com.hexa.users.adapter.in.web;

import com.hexa.users.application.port.in.GetUserByIdUseCase;
import com.hexa.users.application.port.in.RegisterUserUseCase;
import com.hexa.users.domain.model.User;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/users")
class UserController {

    private final RegisterUserUseCase registerUser;
    private final GetUserByIdUseCase getUserById;

    UserController(RegisterUserUseCase registerUser, GetUserByIdUseCase getUserById) {
        this.registerUser = registerUser;
        this.getUserById = getUserById;
    }

    @PostMapping
    ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterUserRequest request) {
        User user = registerUser.register(request.email(), request.displayName());
        return ResponseEntity.status(HttpStatus.CREATED).body(UserResponse.from(user));
    }

    @GetMapping("/{id}")
    ResponseEntity<UserResponse> getById(@PathVariable UUID id) {
        return getUserById.getById(id)
                .map(UserResponse::from)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    record RegisterUserRequest(
            @Email @NotBlank String email,
            @NotBlank String displayName
    ) {
    }

    record UserResponse(UUID id, String email, String displayName) {
        static UserResponse from(User u) {
            return new UserResponse(u.id(), u.email(), u.displayName());
        }
    }
}
