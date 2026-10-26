package com.soccman.orders.domain;

public class PolicyService {

    public boolean requiresApproval(Order order) {
        return order.amount() >= 50_000_000;
    }

    public boolean canCreateOrder(boolean customerOverdue) {
        return !customerOverdue;
    }

}
