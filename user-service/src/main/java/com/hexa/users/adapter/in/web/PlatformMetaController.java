package com.hexa.users.adapter.in.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/platform")
class PlatformMetaController {

    @GetMapping("/meta")
    Map<String, Object> meta() {
        return Map.of(
                "name", "hexa-microservices-platform",
                "phase", "development",
                "message", "Próximamente (en desarrollo)",
                "timestamp", Instant.now().toString()
        );
    }
}
