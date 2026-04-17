package com.hexa.users.domain.model;

import java.util.UUID;

public record User(UUID id, String email, String displayName) {
}
