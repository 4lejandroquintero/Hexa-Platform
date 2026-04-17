package com.hexa.orders.application.port.in;

import com.hexa.orders.domain.model.Order;

import java.util.List;

public interface ListOrdersUseCase {

    List<Order> listAll();
}
