package com.example.testtask.api.dto;

import com.example.testtask.domain.order.Order;
import com.example.testtask.domain.order.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrderResponse {

    private final Long id;
    private final Long memberId;
    private final LocalDateTime orderDate;
    private final OrderStatus status;
    private final BigDecimal totalAmount;

    public OrderResponse(Order order) {
        this.id = order.getId();
        this.memberId = order.getMember().getId();
        this.orderDate = order.getOrderDate();
        this.status = order.getStatus();
        this.totalAmount = order.getTotalAmount();
    }

    public Long getId() {
        return id;
    }

    public Long getMemberId() {
        return memberId;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
}
