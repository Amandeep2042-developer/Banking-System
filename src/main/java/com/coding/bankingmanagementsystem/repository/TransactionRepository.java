package com.coding.bankingmanagementsystem.repository;

import com.coding.bankingmanagementsystem.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction , Long> {
}
