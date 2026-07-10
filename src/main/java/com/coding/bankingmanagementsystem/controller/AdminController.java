package com.coding.bankingmanagementsystem.controller;

import com.coding.bankingmanagementsystem.dto.UpdateUserRequestDto;
import com.coding.bankingmanagementsystem.dto.UpdateUserResponseDto;
import com.coding.bankingmanagementsystem.service.BankUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private  final BankUserService bankUserService ;
    @PatchMapping("/partialUpdate/id/{id}")
    public ResponseEntity<UpdateUserResponseDto> updateUser(@RequestBody UpdateUserRequestDto updateUserRequestDto , @PathVariable Long id ){
        return  ResponseEntity.ok(bankUserService.updateUser(updateUserRequestDto , id));
    }


}
