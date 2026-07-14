package com.coding.bankingmanagementsystem.controller;

import com.coding.bankingmanagementsystem.dto.AccountRequestDto;
import com.coding.bankingmanagementsystem.dto.AccountResponseDto;
import com.coding.bankingmanagementsystem.entity.BankUser;
import com.coding.bankingmanagementsystem.repository.BankUserRepository;
import com.coding.bankingmanagementsystem.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.apache.coyote.http11.Constants.a;

@RestController
@RequestMapping("/account")
@RequiredArgsConstructor
public class AccountController {
    private  final AccountService accountService ;
    private final BankUserRepository bankUserRepository;


    @PostMapping("/createAccount")
    public ResponseEntity<AccountResponseDto> createNewAccount(@RequestBody AccountRequestDto accountRequestDto ){

        return ResponseEntity.ok(accountService.createNewAccount(accountRequestDto));
    }


    @GetMapping("/myAccounts")
    public ResponseEntity<List<AccountResponseDto>> viewCurrentUserAccount(){
        BankUser bankUser = (BankUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(accountService.viewCurrentUserAccounts(bankUser.getId()));
    }


}
