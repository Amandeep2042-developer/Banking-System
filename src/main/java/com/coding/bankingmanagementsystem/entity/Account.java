package com.coding.bankingmanagementsystem.entity;

import com.coding.bankingmanagementsystem.Enum.AccountStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long  accountNumber;
    private String accountType;
    private Long balance;

    @Enumerated(EnumType.STRING)
    private AccountStatus accountStatus;

    @ManyToOne
    @JoinColumn
    private  Customer customer ;

    @CreationTimestamp
    private LocalDateTime createdAt;

@OneToMany(mappedBy = "account", cascade =  CascadeType.ALL , fetch = FetchType.EAGER)
private List<Transaction> transaction = new ArrayList<>();


}
