package com.hexa.orders.application.port.in;

import com.hexa.orders.domain.model.Order;

import java.math.BigDecimal;
import java.util.UUID;

public interface CreateOrderUseCase {

    Order create(UUID userId, String productCode, BigDecimal amount);
}
