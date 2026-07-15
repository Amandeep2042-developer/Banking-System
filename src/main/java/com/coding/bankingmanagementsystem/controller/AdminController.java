package com.coding.bankingmanagementsystem.controller;

import com.coding.bankingmanagementsystem.dto.*;
import com.coding.bankingmanagementsystem.service.AccountService;
import com.coding.bankingmanagementsystem.service.BankUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private  final BankUserService bankUserService ;
private final AccountService accountService;
    @PatchMapping("/updateUserStatus/id/{id}")
    public ResponseEntity<UpdateUserResponseDto> updateUser(@RequestBody UpdateUserRequestDto updateUserRequestDto , @PathVariable Long id ){
        return  ResponseEntity.ok(bankUserService.updateUser(updateUserRequestDto , id));
    }

    @PatchMapping("/updateAccountStatus")
    public ResponseEntity<UpdateUserResponseDto> updateStatus(@RequestBody UpdateUserRequestDto updateUserRequestDto){
        return ResponseEntity.ok(bankUserService.updateStatus(updateUserRequestDto));
    }

    @GetMapping("/viewAllCustomers")
    public ResponseEntity<List<CustomerProfileUpdateResponseDto>> viewAllCustomer(){
        return ResponseEntity.ok(bankUserService.viewAllCustomers());
    }


    @GetMapping("/viewAllAccounts")
    public ResponseEntity<List<AccountResponseDto>> viewAllAccounts(){
        return ResponseEntity.ok(accountService.viewAllAccounts());
    }

    @PostMapping("/onBoardNewAdmin")
    public ResponseEntity<String> addNewAdmin(@RequestBody AddAdminRequestDto addAdminRequestDto){
        String message = bankUserService.addNewAdmin(addAdminRequestDto);
        return ResponseEntity.ok(message);
    }
}
