package com.coding.bankingmanagementsystem.controller;

import com.coding.bankingmanagementsystem.dto.*;
import com.coding.bankingmanagementsystem.service.BankUserService;
import com.coding.bankingmanagementsystem.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bankUser")
@RequiredArgsConstructor
public class AuthController {
  private  final BankUserService bankUserService;


    @PostMapping("/register")
    public  ResponseEntity<String> userRegister(@RequestBody RegisterRequestDto registerRequestDto){
        String  message = bankUserService.registerNewUser(registerRequestDto);
        return ResponseEntity.ok(message);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> userLogin(@RequestBody LoginRequestDto loginRequestDto){
        return  ResponseEntity.ok(bankUserService.userLogin(loginRequestDto));
    }


}
