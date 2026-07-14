package com.coding.bankingmanagementsystem.service;


import com.coding.bankingmanagementsystem.dto.*;

public interface TransactionService {
    TransactionResponseDto deposit(DepositRequestDto depositRequestDto);

    TransactionResponseDto withdraw(WithdrawRequestDto withdrawRequestDto);

    TransferResponseDto transfer(TransferRequestDto transferRequestDto);
}
