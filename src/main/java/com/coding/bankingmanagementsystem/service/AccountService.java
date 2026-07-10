package com.coding.bankingmanagementsystem.service;


import com.coding.bankingmanagementsystem.dto.AccountRequestDto;
import com.coding.bankingmanagementsystem.dto.AccountResponseDto;

public interface AccountService {
    AccountResponseDto createNewAccount(AccountRequestDto accountRequestDto);


    AccountResponseDto viewCurrentUserAccount(Long id);
}
