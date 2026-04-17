package com.hexa.orders.application.service;

import com.hexa.orders.application.port.in.CreateOrderUseCase;
import com.hexa.orders.application.port.in.ListOrdersUseCase;
import com.hexa.orders.application.port.out.OrderRepositoryPort;
import com.hexa.orders.application.port.out.UserLookupPort;
import com.hexa.orders.domain.model.Order;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class OrderApplicationService implements CreateOrderUseCase, ListOrdersUseCase {

    private final OrderRepositoryPort orderRepository;
    private final UserLookupPort userLookup;

    public OrderApplicationService(OrderRepositoryPort orderRepository, UserLookupPort userLookup) {
        this.orderRepository = orderRepository;
        this.userLookup = userLookup;
    }

    @Override
    @Transactional
    public Order create(UUID userId, String productCode, BigDecimal amount) {
        if (!userLookup.userExists(userId)) {
            throw new IllegalArgumentException("Usuario no encontrado: " + userId);
        }
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("El importe debe ser positivo");
        }
        Order order = new Order(UUID.randomUUID(), userId, productCode, amount);
        return orderRepository.save(order);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> listAll() {
        return orderRepository.findAll();
    }
}
