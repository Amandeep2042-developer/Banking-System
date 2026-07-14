package com.coding.bankingmanagementsystem.dto;

import com.coding.bankingmanagementsystem.Enum.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateUserRequestDto {

    private boolean enabled;
    private AccountStatus accountStatus ;
    private Long accountNumber;
}
