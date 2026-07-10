package com.coding.bankingmanagementsystem.dto;

import lombok.Data;

@Data
public class TransferRequestDto {
    private Long fromAccount;
    private Long toAccount;
    private Long amount ;
    private String remarks;
}
