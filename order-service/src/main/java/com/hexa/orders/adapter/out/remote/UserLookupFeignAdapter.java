package com.hexa.orders.adapter.out.remote;

import com.hexa.orders.application.port.out.UserLookupPort;
import feign.FeignException;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
class UserLookupFeignAdapter implements UserLookupPort {

    private final UserServiceFeignClient userClient;

    UserLookupFeignAdapter(UserServiceFeignClient userClient) {
        this.userClient = userClient;
    }

    @Override
    public boolean userExists(UUID userId) {
        return findUser(userId).isPresent();
    }

    @Override
    public Optional<UserSummary> findUser(UUID userId) {
        try {
            UserServiceFeignClient.UserJson json = userClient.getUser(userId);
            return Optional.of(new UserSummary(json.id(), json.email(), json.displayName()));
        } catch (FeignException.NotFound e) {
            return Optional.empty();
        }
    }
}
