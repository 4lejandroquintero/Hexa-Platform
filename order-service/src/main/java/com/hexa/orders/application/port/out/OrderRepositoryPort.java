package com.hexa.orders.application.port.out;

import com.hexa.orders.domain.model.Order;

import java.util.List;

public interface OrderRepositoryPort {

    Order save(Order order);

    List<Order> findAll();
}
