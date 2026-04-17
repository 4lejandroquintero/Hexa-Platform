package com.hexa.orders.adapter.out.persistence;

import com.hexa.orders.application.port.out.OrderRepositoryPort;
import com.hexa.orders.domain.model.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
class OrderRepositoryAdapter implements OrderRepositoryPort {

    private final OrderJpaRepository jpaRepository;

    OrderRepositoryAdapter(OrderJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Order save(Order order) {
        OrderJpaEntity entity = new OrderJpaEntity(
                order.id(), order.userId(), order.productCode(), order.amount());
        OrderJpaEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public List<Order> findAll() {
        return jpaRepository.findAll().stream().map(this::toDomain).toList();
    }

    private Order toDomain(OrderJpaEntity e) {
        return new Order(e.getId(), e.getUserId(), e.getProductCode(), e.getAmount());
    }
}
