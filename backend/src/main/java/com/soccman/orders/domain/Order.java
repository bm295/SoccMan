package com.soccman.orders.domain;

public record Order(String orderCode, String customerId, long amount, OrderStatus status) {
}
