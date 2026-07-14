package com.coding.bankingmanagementsystem.entity;

import com.coding.bankingmanagementsystem.Enum.TransactionStatus;
import com.coding.bankingmanagementsystem.Enum.TransactionType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long transactionId;

     private Long senderAccount;
    private Long receiverAccount;
    private Long amount ;
    private Long currentBalance;
    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;

    @Enumerated(EnumType.STRING)
    private TransactionStatus transactionStatus ;

    @CreationTimestamp
    private LocalDateTime dateAndTime ;

    private String discription;

    @ManyToOne
    @JoinColumn
    private Account account ;
}
