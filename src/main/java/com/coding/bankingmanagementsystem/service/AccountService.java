package com.coding.bankingmanagementsystem.service;


import com.coding.bankingmanagementsystem.dto.AccountRequestDto;
import com.coding.bankingmanagementsystem.dto.AccountResponseDto;

import java.util.List;

public interface AccountService {
    AccountResponseDto createNewAccount(AccountRequestDto accountRequestDto);

    List<AccountResponseDto> viewCurrentUserAccounts(Long id);

    List<AccountResponseDto> viewAllAccounts();
}
