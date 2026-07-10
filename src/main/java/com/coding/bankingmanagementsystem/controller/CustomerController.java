package com.coding.bankingmanagementsystem.controller;

import com.coding.bankingmanagementsystem.dto.CustomerProfileUpdateRequestDto;
import com.coding.bankingmanagementsystem.dto.CustomerProfileUpdateResponseDto;
import com.coding.bankingmanagementsystem.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;


    @PostMapping("/updateProfile")
    public ResponseEntity<CustomerProfileUpdateResponseDto> updateUser(@RequestBody CustomerProfileUpdateRequestDto customerProfileUpdateRequestDto){
        return ResponseEntity.ok(customerService.updateUserProfile(customerProfileUpdateRequestDto));
    }

}
