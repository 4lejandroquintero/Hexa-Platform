package com.hexa.orders.domain.model;

import java.math.BigDecimal;
import java.util.UUID;

public record Order(UUID id, UUID userId, String productCode, BigDecimal amount) {
}
