package com.coding.bankingmanagementsystem.Enum;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum PermissionType {
    // USER
    USER_CREATE("user:create"),
    USER_READ("user:read"),
    USER_UPDATE("user:update"),


    // CUSTOMER
    CUSTOMER_CREATE("customer:create"),
    CUSTOMER_READ("customer:read"),
    CUSTOMER_UPDATE("customer:update"),

    // ACCOUNT
    ACCOUNT_CREATE("account:create"),
    ACCOUNT_READ("account:read"),
    ACCOUNT_UPDATE("account:update"),

    // TRANSACTION
    TRANSACTION_DEPOSIT("transaction:deposit"),
    TRANSACTION_WITHDRAW("transaction:withdraw"),
    TRANSACTION_TRANSFER("transaction:transfer"),
    TRANSACTION_READ("transaction:read"),



    // ADMIN
    ADMIN_CREATE("admin:create"),
    ADMIN_READ("admin:read"),
    ADMIN_UPDATE("admin:update"),
    ROLE_ASSIGN("role:assign"),
    ROLE_REMOVE("role:remove");

    private final String permission;


}