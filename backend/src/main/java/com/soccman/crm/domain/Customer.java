package com.soccman.crm.domain;

public record Customer(String id, String name, String company, String stage, boolean overdueReceivable) {
}
