package com.coding.bankingmanagementsystem.controller;

import com.coding.bankingmanagementsystem.dto.CustomerProfileUpdateRequestDto;
import com.coding.bankingmanagementsystem.dto.CustomerProfileUpdateResponseDto;
import com.coding.bankingmanagementsystem.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;


    @PostMapping("/updateProfile")
    public ResponseEntity<CustomerProfileUpdateResponseDto> updateUser(@RequestBody CustomerProfileUpdateRequestDto customerProfileUpdateRequestDto){
        return ResponseEntity.ok(customerService.updateUserProfile(customerProfileUpdateRequestDto));
    }


    @GetMapping("/myProfile")
    public  ResponseEntity<CustomerProfileUpdateResponseDto> myProfile(){
        return ResponseEntity.ok(customerService.myProfile());
    }

}
