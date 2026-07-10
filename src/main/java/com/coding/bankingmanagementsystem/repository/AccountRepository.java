package com.coding.bankingmanagementsystem.repository;

import com.coding.bankingmanagementsystem.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account , Long > {
}
