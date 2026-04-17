package com.hexa.orders.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "orders")
class OrderJpaEntity {

    @Id
    private UUID id;

    @Column(nullable = false, name = "user_id")
    private UUID userId;

    @Column(nullable = false, name = "product_code")
    private String productCode;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal amount;

    protected OrderJpaEntity() {
    }

    OrderJpaEntity(UUID id, UUID userId, String productCode, BigDecimal amount) {
        this.id = id;
        this.userId = userId;
        this.productCode = productCode;
        this.amount = amount;
    }

    UUID getId() {
        return id;
    }

    UUID getUserId() {
        return userId;
    }

    String getProductCode() {
        return productCode;
    }

    BigDecimal getAmount() {
        return amount;
    }
}
