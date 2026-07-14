package com.coding.bankingmanagementsystem.dto;

import com.coding.bankingmanagementsystem.Enum.AccountStatus;
import lombok.Data;

@Data
public class UpdateUserResponseDto {
    private boolean enabled ;
    private AccountStatus accountStatus ;
    private Long accountNumber;
}
