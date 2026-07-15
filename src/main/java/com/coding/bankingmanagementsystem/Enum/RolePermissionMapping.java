package com.coding.bankingmanagementsystem.Enum;

import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static com.coding.bankingmanagementsystem.Enum.PermissionType.*;
import static com.coding.bankingmanagementsystem.Enum.RoleType.*;

public class RolePermissionMapping {

    private static final Map<RoleType, Set<PermissionType>> map = Map.of(

         CUSTOMER, Set.of (
                 USER_CREATE, USER_READ, USER_UPDATE, CUSTOMER_CREATE, CUSTOMER_READ, CUSTOMER_UPDATE, ACCOUNT_CREATE, ACCOUNT_READ,
                    ACCOUNT_UPDATE , TRANSACTION_DEPOSIT, TRANSACTION_WITHDRAW ,TRANSACTION_TRANSFER, TRANSACTION_READ
            ),

          ADMIN , Set.of(  USER_CREATE, USER_READ, USER_UPDATE, CUSTOMER_CREATE, CUSTOMER_READ, CUSTOMER_UPDATE, ACCOUNT_CREATE, ACCOUNT_READ,
                    ACCOUNT_UPDATE , TRANSACTION_DEPOSIT, TRANSACTION_WITHDRAW ,TRANSACTION_TRANSFER, TRANSACTION_READ,
                    ADMIN_CREATE, ADMIN_READ, ADMIN_UPDATE, ROLE_ASSIGN, ROLE_REMOVE)

    );


    public static Set<SimpleGrantedAuthority> getAuthoritiesForRole(RoleType roleType) {
        return map.get(roleType).stream()
                .map( permissionType ->  new SimpleGrantedAuthority(permissionType.getPermission()))
                .collect(Collectors.toSet());


    }
}
