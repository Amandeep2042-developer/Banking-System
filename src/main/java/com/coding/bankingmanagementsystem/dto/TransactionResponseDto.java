package com.coding.bankingmanagementsystem.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Data
public class TransactionResponseDto {


    private Long transactionId;
    private Long amount ;
    private String transactionType;
    private String transactionStatus;

    @CreationTimestamp
    private LocalDate transactionDate ;


}
