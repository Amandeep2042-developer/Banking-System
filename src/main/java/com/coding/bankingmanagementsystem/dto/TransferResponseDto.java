package com.coding.bankingmanagementsystem.dto;

import com.coding.bankingmanagementsystem.Enum.TransactionStatus;
import com.coding.bankingmanagementsystem.Enum.TransactionType;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Data
public class TransferResponseDto {



    private Long senderAmount ;
    private Long currentSenderBalance;


    private TransactionType transactionType;
    private TransactionStatus transactionStatus ;

        @CreationTimestamp
        private LocalDateTime dateAndTime ;

        private String discription;



}
