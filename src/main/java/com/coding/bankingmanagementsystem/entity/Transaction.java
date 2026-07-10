package com.coding.bankingmanagementsystem.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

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
    private String transactionType;
    private String transactionStatus;

    @CreationTimestamp
    private LocalDate transactionDate ;

    private String remarks;

    @ManyToOne
    @JoinColumn
    private Account account ;
}
