package com.hexa.orders.adapter.out.remote;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@FeignClient(name = "user-service", path = "/api/users")
interface UserServiceFeignClient {

    @GetMapping("/{id}")
    UserJson getUser(@PathVariable("id") UUID id);

    record UserJson(UUID id, String email, String displayName) {
    }
}
