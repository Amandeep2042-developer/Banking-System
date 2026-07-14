package com.coding.bankingmanagementsystem.dto;

import lombok.Data;

@Data
public class WithdrawRequestDto {
    private Long  accountNumber;

    private Long amount ;
    private String discription;
}
