package com.coding.bankingmanagementsystem.repository;

import com.coding.bankingmanagementsystem.entity.Account;
import com.coding.bankingmanagementsystem.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account , Long > {
    Account findByAccountNumber(Long receiverAccount);

    Account findByAccountNumberAndCustomer(Long senderAccount, Customer customer);
}
