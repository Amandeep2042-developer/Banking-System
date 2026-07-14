package com.coding.bankingmanagementsystem.dto;

import lombok.Data;

@Data
public class TransferRequestDto {

    private Long senderAccount;
    private Long receiverAccount;
    private Long amount ;

    private String discription;

}
