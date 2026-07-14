package com.coding.bankingmanagementsystem.dto;

import com.coding.bankingmanagementsystem.Enum.TransactionStatus;
import com.coding.bankingmanagementsystem.Enum.TransactionType;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class TransactionResponseDto {


    private Long transactionId;
    private Long amount ;
    private TransactionType transactionType;
    private TransactionStatus transactionStatus;
    private String discription;

    @CreationTimestamp
    private LocalDateTime dateAndTime;


}
