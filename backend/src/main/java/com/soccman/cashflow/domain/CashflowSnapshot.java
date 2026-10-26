package com.soccman.cashflow.domain;

public record CashflowSnapshot(long expectedIncoming, long expectedOutgoing, long overdueReceivables, long upcomingPayables) {
}
