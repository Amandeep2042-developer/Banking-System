package com.coding.bankingmanagementsystem.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    @Column(nullable = false)
    private String name ;


    private String address;
    private LocalDate dob ;


    private Long phoneNumber;

    @OneToOne
    @MapsId
    @JoinColumn
    private BankUser bankUser;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL , fetch = FetchType.LAZY)
    private List<Account> accounts = new ArrayList<>();



}
