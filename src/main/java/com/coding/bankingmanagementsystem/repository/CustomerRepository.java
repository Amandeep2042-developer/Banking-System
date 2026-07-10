package com.coding.bankingmanagementsystem.repository;

import com.coding.bankingmanagementsystem.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer , Long > {
}
