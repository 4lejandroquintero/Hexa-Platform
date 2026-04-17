package com.hexa.orders.application.port.out;

import java.util.Optional;
import java.util.UUID;

public interface UserLookupPort {

    boolean userExists(UUID userId);

    Optional<UserSummary> findUser(UUID userId);

    record UserSummary(UUID id, String email, String displayName) {
    }
}
