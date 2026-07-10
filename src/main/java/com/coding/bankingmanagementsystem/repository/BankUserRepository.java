package com.coding.bankingmanagementsystem.repository;

import com.coding.bankingmanagementsystem.entity.BankUser;
import org.springframework.data.jpa.repository.JpaRepository;



import java.util.Optional;

public interface BankUserRepository extends JpaRepository<BankUser , Long> {
    Optional<BankUser> findByUsername(String username);
}
