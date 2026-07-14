package com.coding.bankingmanagementsystem.service;


import com.coding.bankingmanagementsystem.dto.CustomerProfileUpdateRequestDto;
import com.coding.bankingmanagementsystem.dto.CustomerProfileUpdateResponseDto;

public interface CustomerService {
    CustomerProfileUpdateResponseDto updateUserProfile(CustomerProfileUpdateRequestDto customerProfileUpdateRequestDto);

    CustomerProfileUpdateResponseDto myProfile();
}
