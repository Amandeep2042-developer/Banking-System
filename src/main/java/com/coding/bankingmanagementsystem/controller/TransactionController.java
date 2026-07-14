package com.coding.bankingmanagementsystem.controller;

import com.coding.bankingmanagementsystem.dto.*;
import com.coding.bankingmanagementsystem.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transaction")
@RequiredArgsConstructor
public class TransactionController {

 private final TransactionService transactionService;

@PostMapping("/deposit")
    public ResponseEntity<TransactionResponseDto> deposit(@RequestBody DepositRequestDto depositRequestDto ){
    return ResponseEntity.ok(transactionService.deposit(depositRequestDto));
    }



    @PostMapping("/withdraw")
    public ResponseEntity<TransactionResponseDto> withdraw(@RequestBody WithdrawRequestDto withdrawRequestDto){
    return ResponseEntity.ok(transactionService.withdraw(withdrawRequestDto));
    }

    @PostMapping("/transfer")
    public ResponseEntity<TransferResponseDto> transfer(@RequestBody TransferRequestDto transferRequestDto){
    return  ResponseEntity.ok(transactionService.transfer(transferRequestDto));
    }

}
