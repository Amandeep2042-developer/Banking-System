package com.coding.bankingmanagementsystem.Enum;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum PermissionType {

    // User
    USER_READ("user:read"),
    USER_UPDATE("user:update"),

    // Customer
    CUSTOMER_READ("customer:read"),
    CUSTOMER_UPDATE("customer:update"),

    // Account
    ACCOUNT_CREATE("account:create"),
    ACCOUNT_READ("account:read"),
    ACCOUNT_UPDATE("account:update"),

    // Transaction
    TRANSACTION_DEPOSIT("transaction:deposit"),
    TRANSACTION_WITHDRAW("transaction:withdraw"),
    TRANSACTION_TRANSFER("transaction:transfer"),
    TRANSACTION_READ("transaction:read"),

    // Admin
    ADMIN_READ("admin:read"),
    ADMIN_UPDATE("admin:update"),
    ADMIN_APPROVE_ACCOUNT("admin:approve"),
    ADMIN_DISABLE_USER("admin:disable");

    private final String permission;
}