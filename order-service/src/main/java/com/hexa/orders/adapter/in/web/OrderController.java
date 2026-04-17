package com.hexa.orders.adapter.in.web;

import com.hexa.orders.application.port.in.CreateOrderUseCase;
import com.hexa.orders.application.port.in.ListOrdersUseCase;
import com.hexa.orders.domain.model.Order;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
class OrderController {

    private final CreateOrderUseCase createOrder;
    private final ListOrdersUseCase listOrders;

    OrderController(CreateOrderUseCase createOrder, ListOrdersUseCase listOrders) {
        this.createOrder = createOrder;
        this.listOrders = listOrders;
    }

    @PostMapping
    ResponseEntity<OrderResponse> create(@Valid @RequestBody CreateOrderRequest request) {
        Order order = createOrder.create(request.userId(), request.productCode(), request.amount());
        return ResponseEntity.status(HttpStatus.CREATED).body(OrderResponse.from(order));
    }

    @GetMapping
    List<OrderResponse> list() {
        return listOrders.listAll().stream().map(OrderResponse::from).toList();
    }

    record CreateOrderRequest(
            @NotNull UUID userId,
            @NotBlank String productCode,
            @NotNull @DecimalMin(value = "0.01", inclusive = true) BigDecimal amount
    ) {
    }

    record OrderResponse(UUID id, UUID userId, String productCode, BigDecimal amount) {
        static OrderResponse from(Order o) {
            return new OrderResponse(o.id(), o.userId(), o.productCode(), o.amount());
        }
    }
}
